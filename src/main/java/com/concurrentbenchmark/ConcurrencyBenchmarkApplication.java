package com.concurrentbenchmark;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Concurrency Benchmark Spring Boot application.
 * <p>
 * This application provides REST endpoints to benchmark different multithreading
 * strategies using Spring Boot and Java 17.
 */
@SpringBootApplication
public class ConcurrencyBenchmarkApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConcurrencyBenchmarkApplication.class, args);
    }
}



