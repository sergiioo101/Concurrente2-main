package com.concurrentbenchmark.controller;

import com.concurrentbenchmark.domain.BenchmarkMode;
import com.concurrentbenchmark.dto.BenchmarkRequest;
import com.concurrentbenchmark.dto.BenchmarkResponse;
import com.concurrentbenchmark.dto.ModeInfoDTO;
import com.concurrentbenchmark.service.BenchmarkService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * REST controller exposing endpoints to start benchmarks, fetch the last result,
 * and list supported benchmark modes. Returns dummy data for now.
 */
@RestController
@RequestMapping("/benchmark")
public class BenchmarkController {

    private final BenchmarkService benchmarkService;

    public BenchmarkController(BenchmarkService benchmarkService) {
        this.benchmarkService = benchmarkService;
    }

    /**
     * Starts a benchmark run with provided parameters. Currently returns a dummy response.
     */
    @PostMapping("/start")
    public ResponseEntity<BenchmarkResponse> startBenchmark(@Validated @RequestBody(required = false) BenchmarkRequest request,
                                                            @RequestParam(value = "tasks", required = false) Integer tasks,
                                                            @RequestParam(value = "threads", required = false) Integer threads,
                                                            @RequestParam(value = "taskType", required = false) String taskType,
                                                            @RequestParam(value = "executorType", required = false) String executorType) {
        BenchmarkResponse response = benchmarkService.startBenchmark(BenchmarkRequest.merge(request, tasks, threads, taskType, executorType));
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    /**
     * Returns the last benchmark result if available; otherwise 204 No Content.
     */
    @GetMapping("/result")
    public ResponseEntity<BenchmarkResponse> getLastResult() {
        Optional<BenchmarkResponse> result = benchmarkService.getLastResult();
        return result.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.noContent().build());
    }

    /**
     * Lists available benchmark modes with short descriptions.
     */
    @GetMapping("/modes")
    public ResponseEntity<List<ModeInfoDTO>> getModes() {
        return ResponseEntity.ok(benchmarkService.getModes());
    }
}



