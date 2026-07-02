package com.orchestrator.platform.knowledgememoryruntime.observability;

public interface CompressionRatioTelemetry {
    void record(double ratio);
}