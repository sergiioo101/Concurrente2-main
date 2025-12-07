package com.concurrentbenchmark.tasks;

/**
 * CPU-bound prime counting in range 1..N, where N ~= workFactor * 10_000.
 */
public class PrimeTask implements BenchmarkTask {
    private final int workFactor;

    public PrimeTask(int workFactor) {
        this.workFactor = Math.max(1, workFactor);
    }

    @Override
    public Void call() {
        int max = workFactor * 10_000;
        int count = 0;
        for (int n = 2; n <= max; n++) {
            if (isPrime(n)) count++;
        }
        // prevent dead-code elimination
        Blackhole.consume(count);
        return null;
    }

    private boolean isPrime(int n) {
        if (n % 2 == 0) return n == 2;
        int limit = (int) Math.sqrt(n);
        for (int d = 3; d <= limit; d += 2) {
            if (n % d == 0) return false;
        }
        return true;
    }
}


