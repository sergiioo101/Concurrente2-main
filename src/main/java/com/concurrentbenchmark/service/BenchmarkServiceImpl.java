package com.concurrentbenchmark.service;

import com.concurrentbenchmark.domain.BenchmarkMode;
import com.concurrentbenchmark.domain.TaskType;
import com.concurrentbenchmark.dto.BenchmarkRequest;
import com.concurrentbenchmark.dto.BenchmarkResponse;
import com.concurrentbenchmark.dto.ModeInfoDTO;
import com.concurrentbenchmark.dto.ModeResultDTO;
import com.concurrentbenchmark.tasks.BenchmarkTask;
import com.concurrentbenchmark.util.Stopwatch;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.*;

/**
 * Full implementation orchestrating three benchmark modes and computing metrics.
 */
@Service
public class BenchmarkServiceImpl implements BenchmarkService {

    private final AsyncTaskService asyncTaskService;
    private final ResultStore resultStore;

    public BenchmarkServiceImpl(AsyncTaskService asyncTaskService, ResultStore resultStore) {
        this.asyncTaskService = asyncTaskService;
        this.resultStore = resultStore;
    }

    @Override
    public BenchmarkResponse startBenchmark(BenchmarkRequest request) {
        int tasks = Math.max(1, request.getTasks());
        int threads = Math.max(1, request.getThreads());
        String taskTypeStr = request.getTaskType() == null ? "PRIMES" : request.getTaskType().trim().toUpperCase();
        TaskType taskType = TaskType.valueOf(taskTypeStr);
        String executorType = request.getExecutorType() == null ? "FIXED" : request.getExecutorType().trim().toUpperCase();

        int workFactor = chooseWorkFactor(taskType);
        List<Callable<Void>> callables = BenchmarkTask.createTasks(taskType, tasks, workFactor);

        long tSeq = runSequential(callables);
        long tExec = runWithExecutor(callables, threads, executorType);
        long tAsync = runWithSpringAsync(callables);

        double speedupExec = (double) tSeq / (double) tExec;
        double speedupAsync = (double) tSeq / (double) tAsync;
        double effExec = speedupExec / threads;
        double effAsync = speedupAsync / threads;

        List<ModeResultDTO> results = new ArrayList<>();
        results.add(new ModeResultDTO(BenchmarkMode.SEQUENTIAL.name(), nanosToMillis(tSeq), 1.0, 1.0, 1));
        results.add(new ModeResultDTO(BenchmarkMode.EXECUTOR_SERVICE.name(), nanosToMillis(tExec), round(speedupExec), round(effExec), threads));
        results.add(new ModeResultDTO(BenchmarkMode.SPRING_ASYNC.name(), nanosToMillis(tAsync), round(speedupAsync), round(effAsync), threads));

        BenchmarkResponse response = new BenchmarkResponse(tasks, threads, results);
        this.resultStore.save(response);
        return response;
    }

    @Override
    public Optional<BenchmarkResponse> getLastResult() {
        return resultStore.get();
    }

    @Override
    public List<ModeInfoDTO> getModes() {
        return Arrays.asList(
                new ModeInfoDTO(BenchmarkMode.SEQUENTIAL.name(), "Ejecución secuencial en un solo hilo"),
                new ModeInfoDTO(BenchmarkMode.EXECUTOR_SERVICE.name(), "Pool manual con ExecutorService (Fixed/Cached)"),
                new ModeInfoDTO(BenchmarkMode.SPRING_ASYNC.name(), "Ejecución asíncrona con @Async y TaskExecutor")
        );
    }

    private int chooseWorkFactor(TaskType type) {
        return switch (type) {
            case PRIMES -> 8;      // ~80k range
            case MATRIX -> 40;     // size ~ 65-80
            case HASH -> 8;        // ~40k hashes
        };
    }

    private long runSequential(List<Callable<Void>> callables) {
        Stopwatch sw = Stopwatch.startNew();
        for (Callable<Void> c : callables) {
            try {
                c.call();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        sw.stop();
        return sw.elapsedNanos();
    }

    private long runWithExecutor(List<Callable<Void>> callables, int threads, String executorType) {
        ExecutorService executor = "CACHED".equals(executorType)
                ? Executors.newCachedThreadPool()
                : Executors.newFixedThreadPool(threads);
        Stopwatch sw = Stopwatch.startNew();
        try {
            List<Future<Void>> futures = new ArrayList<>(callables.size());
            for (Callable<Void> c : callables) {
                futures.add(executor.submit(c));
            }
            for (Future<Void> f : futures) {
                f.get();
            }
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(ie);
        } catch (ExecutionException ee) {
            throw new RuntimeException(ee);
        } finally {
            executor.shutdown();
        }
        sw.stop();
        return sw.elapsedNanos();
    }

    private long runWithSpringAsync(List<Callable<Void>> callables) {
        Stopwatch sw = Stopwatch.startNew();
        List<CompletableFuture<Void>> futures = new ArrayList<>(callables.size());
        for (Callable<Void> c : callables) {
            futures.add(asyncTaskService.submit(c));
        }
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
        sw.stop();
        return sw.elapsedNanos();
    }

    private long nanosToMillis(long nanos) {
        return nanos / 1_000_000L;
    }

    private double round(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}


