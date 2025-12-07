package com.concurrentbenchmark.service;

import com.concurrentbenchmark.dto.BenchmarkResponse;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

/**
 * In-memory store for the last benchmark result. Structure only; logic is minimal.
 */
@Component
public class ResultStore {

    private final AtomicReference<BenchmarkResponse> last = new AtomicReference<>();

    public void save(BenchmarkResponse response) {
        last.set(response);
    }

    public Optional<BenchmarkResponse> get() {
        return Optional.ofNullable(last.get());
    }
}



