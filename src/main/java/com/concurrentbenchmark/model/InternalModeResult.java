package com.concurrentbenchmark.model;

/**
 * Internal POJO capturing raw results per mode before aggregation.
 */
public class InternalModeResult {
    private String mode;
    private long timeNanos;
    private int threadsUsed;
    private int tasks;

    public InternalModeResult() {
    }

    public InternalModeResult(String mode, long timeNanos, int threadsUsed, int tasks) {
        this.mode = mode;
        this.timeNanos = timeNanos;
        this.threadsUsed = threadsUsed;
        this.tasks = tasks;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public long getTimeNanos() {
        return timeNanos;
    }

    public void setTimeNanos(long timeNanos) {
        this.timeNanos = timeNanos;
    }

    public int getThreadsUsed() {
        return threadsUsed;
    }

    public void setThreadsUsed(int threadsUsed) {
        this.threadsUsed = threadsUsed;
    }

    public int getTasks() {
        return tasks;
    }

    public void setTasks(int tasks) {
        this.tasks = tasks;
    }
}



