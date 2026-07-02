package com.orchestrator.platform.promptruntime.observability;

public interface OptimizationMetricsTelemetry {
    void record(long tokenSavings, double costEstimate);
}