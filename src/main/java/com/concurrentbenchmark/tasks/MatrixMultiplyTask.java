package com.concurrentbenchmark.tasks;

import java.util.Random;

/**
 * Multiply two square matrices of size S, where S ~= min(150, 25 + workFactor).
 */
public class MatrixMultiplyTask implements BenchmarkTask {
    private final int size;

    public MatrixMultiplyTask(int workFactor) {
        int s = 25 + Math.max(1, workFactor);
        this.size = Math.min(150, s);
    }

    @Override
    public Void call() {
        int n = size;
        double[][] a = new double[n][n];
        double[][] b = new double[n][n];
        double[][] c = new double[n][n];
        Random rnd = new Random(1234L);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = rnd.nextDouble();
                b[i][j] = rnd.nextDouble();
            }
        }
        for (int i = 0; i < n; i++) {
            for (int k = 0; k < n; k++) {
                double aik = a[i][k];
                for (int j = 0; j < n; j++) {
                    c[i][j] += aik * b[k][j];
                }
            }
        }
        double checksum = 0.0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                checksum += c[i][j];
            }
        }
        Blackhole.consume(checksum);
        return null;
    }
}


