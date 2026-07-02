package com.orchestrator.platform.toolruntime.domain.model;

import java.time.Duration;

public record ToolStatistics(
        Duration executionTime,
        int retries,
        double estimatedCost,
        int bytesIn,
        int bytesOut
) {
    public static ToolStatistics empty() {
        return new ToolStatistics(Duration.ZERO, 0, 0.0d, 0, 0);
    }
}