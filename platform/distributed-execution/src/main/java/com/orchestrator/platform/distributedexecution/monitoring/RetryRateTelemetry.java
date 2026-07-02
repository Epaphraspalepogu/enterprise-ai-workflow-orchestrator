package com.orchestrator.platform.distributedexecution.monitoring;

public interface RetryRateTelemetry {
    void recordRetry(String executionId, int attempt);
}