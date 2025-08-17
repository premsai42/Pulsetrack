package com.pulsetrack.sdk.model;

import java.time.LocalDateTime;

public class HealthCheckResult {

    private String url;
    private String status;
    private LocalDateTime timestamp;

    public HealthCheckResult(String url, String status, LocalDateTime timestamp) {
        this.url = url;
        this.status = status;
        this.timestamp = timestamp;
    }

    // Getters and setters
    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
