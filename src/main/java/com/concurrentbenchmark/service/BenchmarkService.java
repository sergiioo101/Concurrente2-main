package com.concurrentbenchmark.service;

import com.concurrentbenchmark.dto.BenchmarkRequest;
import com.concurrentbenchmark.dto.BenchmarkResponse;
import com.concurrentbenchmark.dto.ModeInfoDTO;

import java.util.List;
import java.util.Optional;

/**
 * Service API to orchestrate benchmark execution and expose results.
 */
public interface BenchmarkService {

    BenchmarkResponse startBenchmark(BenchmarkRequest request);

    Optional<BenchmarkResponse> getLastResult();

    List<ModeInfoDTO> getModes();
}



