package com.concurrentbenchmark.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;

/**
 * Service exposing @Async methods to run Callable tasks asynchronously.
 */
@Service
public class AsyncTaskService {

    @Async("benchmarkTaskExecutor")
    public CompletableFuture<Void> submit(Callable<Void> callable) {
        try {
            callable.call();
            return CompletableFuture.completedFuture(null);
        } catch (Exception e) {
            CompletableFuture<Void> f = new CompletableFuture<>();
            f.completeExceptionally(e);
            return f;
        }
    }
}


