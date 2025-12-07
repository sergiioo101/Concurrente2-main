package com.concurrentbenchmark.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * Request payload for starting a benchmark. Contains basic parameters such as
 * number of tasks, threads, task type and optional executor type.
 */
public class BenchmarkRequest {

    @Min(1)
    private int tasks;

    @Min(1)
    private int threads;

    @NotNull
    private String taskType; // PRIMES | MATRIX | HASH

    private String executorType; // FIXED | CACHED (optional)

    public BenchmarkRequest() {
    }

    public BenchmarkRequest(int tasks, int threads, String taskType, String executorType) {
        this.tasks = tasks;
        this.threads = threads;
        this.taskType = taskType;
        this.executorType = executorType;
    }

    public int getTasks() {
        return tasks;
    }

    public void setTasks(int tasks) {
        this.tasks = tasks;
    }

    public int getThreads() {
        return threads;
    }

    public void setThreads(int threads) {
        this.threads = threads;
    }

    public String getTaskType() {
        return taskType;
    }

    public void setTaskType(String taskType) {
        this.taskType = taskType;
    }

    public String getExecutorType() {
        return executorType;
    }

    public void setExecutorType(String executorType) {
        this.executorType = executorType;
    }

    /**
     * Utility to merge query params with body. Query params override when provided.
     */
    public static BenchmarkRequest merge(BenchmarkRequest body,
                                         Integer tasks,
                                         Integer threads,
                                         String taskType,
                                         String executorType) {
        BenchmarkRequest base = body != null ? body : new BenchmarkRequest(10, 4, "PRIMES", "FIXED");
        int mergedTasks = tasks != null ? tasks : base.getTasks();
        int mergedThreads = threads != null ? threads : base.getThreads();
        String mergedTaskType = taskType != null ? taskType : base.getTaskType();
        String mergedExecutor = executorType != null ? executorType : base.getExecutorType();
        return new BenchmarkRequest(mergedTasks, mergedThreads, mergedTaskType, mergedExecutor);
    }
}



