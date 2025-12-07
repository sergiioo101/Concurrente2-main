package com.concurrentbenchmark.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

/**
 * Async configuration enabling @Async and providing a named ThreadPoolTaskExecutor.
 */
@Configuration
@EnableAsync
public class AsyncConfig {

    @Bean(name = "benchmarkTaskExecutor")
    public Executor benchmarkTaskExecutor() {
        ThreadPoolTaskExecutor exec = new ThreadPoolTaskExecutor();
        exec.setCorePoolSize(8);
        exec.setMaxPoolSize(16);
        exec.setQueueCapacity(200);
        exec.setThreadNamePrefix("bench-async-");
        exec.initialize();
        return exec;
    }
}


