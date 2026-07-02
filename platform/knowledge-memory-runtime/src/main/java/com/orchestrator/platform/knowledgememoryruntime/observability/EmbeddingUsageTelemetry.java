package com.orchestrator.platform.knowledgememoryruntime.observability;

public interface EmbeddingUsageTelemetry {
    void record(String modelId, int textCount);
}