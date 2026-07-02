package com.orchestrator.platform.promptruntime.observability;

public interface EvaluationMetricsTelemetry {
    void record(String metric, double score);
}