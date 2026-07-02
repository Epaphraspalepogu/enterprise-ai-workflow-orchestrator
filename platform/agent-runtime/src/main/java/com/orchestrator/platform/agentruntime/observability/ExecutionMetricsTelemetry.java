package com.orchestrator.platform.agentruntime.observability;

public interface ExecutionMetricsTelemetry {
    void incrementSuccess();

    void incrementFailure();

    void incrementRetry();
}