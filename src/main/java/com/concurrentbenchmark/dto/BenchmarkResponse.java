package com.concurrentbenchmark.dto;

import java.util.ArrayList;
import java.util.List;

/**
 * API response for benchmark execution containing aggregated info and per-mode results.
 */
public class BenchmarkResponse {
    private int totalTasks;
    private int threadsUsed;
    private List<ModeResultDTO> results = new ArrayList<>();

    public BenchmarkResponse() {
    }

    public BenchmarkResponse(int totalTasks, int threadsUsed, List<ModeResultDTO> results) {
        this.totalTasks = totalTasks;
        this.threadsUsed = threadsUsed;
        this.results = results;
    }

    public int getTotalTasks() {
        return totalTasks;
    }

    public void setTotalTasks(int totalTasks) {
        this.totalTasks = totalTasks;
    }

    public int getThreadsUsed() {
        return threadsUsed;
    }

    public void setThreadsUsed(int threadsUsed) {
        this.threadsUsed = threadsUsed;
    }

    public List<ModeResultDTO> getResults() {
        return results;
    }

    public void setResults(List<ModeResultDTO> results) {
        this.results = results;
    }
}



