package com.concurrentbenchmark.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Aggregated benchmark results combining internal per-mode measurements.
 */
public class BenchmarkAggregate {
    private List<InternalModeResult> results = new ArrayList<>();

    public BenchmarkAggregate() {
    }

    public BenchmarkAggregate(List<InternalModeResult> results) {
        this.results = results;
    }

    public List<InternalModeResult> getResults() {
        return results;
    }

    public void setResults(List<InternalModeResult> results) {
        this.results = results;
    }
}



