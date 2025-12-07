package com.concurrentbenchmark.dto;

/**
 * Transport object holding per-mode benchmark metrics for API responses.
 */
public class ModeResultDTO {
    private String mode;
    private long timeMs;
    private Double speedup;
    private Double efficiency;
    private int threadsUsed;

    public ModeResultDTO() {
    }

    public ModeResultDTO(String mode, long timeMs, Double speedup, Double efficiency, int threadsUsed) {
        this.mode = mode;
        this.timeMs = timeMs;
        this.speedup = speedup;
        this.efficiency = efficiency;
        this.threadsUsed = threadsUsed;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public long getTimeMs() {
        return timeMs;
    }

    public void setTimeMs(long timeMs) {
        this.timeMs = timeMs;
    }

    public Double getSpeedup() {
        return speedup;
    }

    public void setSpeedup(Double speedup) {
        this.speedup = speedup;
    }

    public Double getEfficiency() {
        return efficiency;
    }

    public void setEfficiency(Double efficiency) {
        this.efficiency = efficiency;
    }

    public int getThreadsUsed() {
        return threadsUsed;
    }

    public void setThreadsUsed(int threadsUsed) {
        this.threadsUsed = threadsUsed;
    }
}



