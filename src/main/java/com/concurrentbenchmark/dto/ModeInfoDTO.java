package com.concurrentbenchmark.dto;

/**
 * Basic info about a benchmark mode to present in the API.
 */
public class ModeInfoDTO {
    private String mode;
    private String description;

    public ModeInfoDTO() {
    }

    public ModeInfoDTO(String mode, String description) {
        this.mode = mode;
        this.description = description;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}



