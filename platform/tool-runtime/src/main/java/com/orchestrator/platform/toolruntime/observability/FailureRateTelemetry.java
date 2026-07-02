package com.orchestrator.platform.toolruntime.observability;

public interface FailureRateTelemetry {
    void recordFailure(String toolId, String reason);
}