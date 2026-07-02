package com.orchestrator.platform.toolruntime.observability;

public interface SuccessRateTelemetry {
    void recordSuccess(String toolId);
}