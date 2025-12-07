package com.concurrentbenchmark.tasks;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Repeatedly hashes strings using SHA-256 for a number of iterations.
 */
public class HashTask implements BenchmarkTask {
    private final int iterations;

    public HashTask(int workFactor) {
        this.iterations = Math.max(1, workFactor) * 5_000;
    }

    @Override
    public Void call() {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] last = new byte[] {1,2,3};
            long acc = 0;
            for (int i = 0; i < iterations; i++) {
                byte[] in = ("payload-" + i).getBytes(StandardCharsets.UTF_8);
                md.update(last);
                byte[] out = md.digest(in);
                // accumulate to avoid elimination
                acc += (out[0] & 0xFF);
                last = out;
            }
            Blackhole.consume(acc);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
        return null;
    }
}


