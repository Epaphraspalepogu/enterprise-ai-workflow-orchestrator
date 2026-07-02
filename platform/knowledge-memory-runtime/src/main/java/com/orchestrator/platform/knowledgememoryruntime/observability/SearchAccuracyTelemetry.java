package com.orchestrator.platform.knowledgememoryruntime.observability;

public interface SearchAccuracyTelemetry {
    void record(double score);
}