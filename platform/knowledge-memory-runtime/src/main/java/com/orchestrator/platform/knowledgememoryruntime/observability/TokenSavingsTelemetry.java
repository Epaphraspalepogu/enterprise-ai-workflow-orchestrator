package com.orchestrator.platform.knowledgememoryruntime.observability;

public interface TokenSavingsTelemetry {
    void record(long tokensSaved);
}