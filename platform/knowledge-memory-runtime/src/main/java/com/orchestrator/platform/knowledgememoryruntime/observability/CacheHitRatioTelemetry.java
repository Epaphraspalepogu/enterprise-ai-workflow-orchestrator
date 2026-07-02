package com.orchestrator.platform.knowledgememoryruntime.observability;

public interface CacheHitRatioTelemetry {
    void record(double ratio);
}