package com.concurrentbenchmark.util;

/**
 * Simple stopwatch utility based on System.nanoTime().
 */
public class Stopwatch {
    private long start;
    private long end;

    public static Stopwatch startNew() {
        Stopwatch sw = new Stopwatch();
        sw.start();
        return sw;
    }

    public void start() {
        this.start = System.nanoTime();
        this.end = 0L;
    }

    public void stop() {
        this.end = System.nanoTime();
    }

    public long elapsedNanos() {
        long stopTs = (end == 0L) ? System.nanoTime() : end;
        return stopTs - start;
    }

    public long elapsedMillis() {
        return elapsedNanos() / 1_000_000L;
    }
}



