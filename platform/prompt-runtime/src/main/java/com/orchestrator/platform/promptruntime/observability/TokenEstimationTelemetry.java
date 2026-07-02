package com.orchestrator.platform.promptruntime.observability;

public interface TokenEstimationTelemetry {
    void record(long estimatedTokens);
}