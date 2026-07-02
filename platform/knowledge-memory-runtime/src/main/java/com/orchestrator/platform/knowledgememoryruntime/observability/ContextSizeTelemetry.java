package com.orchestrator.platform.knowledgememoryruntime.observability;

public interface ContextSizeTelemetry {
    void record(int segmentCount, long estimatedTokens);
}