package com.orchestrator.platform.toolruntime.observability;

public interface RetryTelemetry {
    void recordRetry(String toolId, int attempt);
}