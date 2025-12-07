package com.concurrentbenchmark.tasks;

/**
 * Minimal blackhole to prevent JIT dead-code elimination by keeping results alive.
 */
final class Blackhole {
    private static volatile Object SINK;

    static void consume(Object o) {
        SINK = o;
    }

    static void consume(long v) {
        SINK = v;
    }

    static void consume(int v) {
        SINK = v;
    }
}



