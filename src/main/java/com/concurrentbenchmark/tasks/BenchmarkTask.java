package com.concurrentbenchmark.tasks;

import com.concurrentbenchmark.domain.TaskType;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/**
 * Contract for benchmark tasks. Implementations simulate CPU-bound work.
 */
public interface BenchmarkTask extends Callable<Void> {

    @Override
    Void call() throws Exception;

    /**
     * Factory to create a list of tasks for a given type and size.
     */
    static List<Callable<Void>> createTasks(TaskType type, int tasks, int workFactor) {
        List<Callable<Void>> list = new ArrayList<>(tasks);
        for (int i = 0; i < tasks; i++) {
            switch (type) {
                case PRIMES -> list.add(new PrimeTask(workFactor));
                case MATRIX -> list.add(new MatrixMultiplyTask(workFactor));
                case HASH -> list.add(new HashTask(workFactor));
                default -> throw new IllegalArgumentException("Unsupported task type: " + type);
            }
        }
        return list;
    }
}


