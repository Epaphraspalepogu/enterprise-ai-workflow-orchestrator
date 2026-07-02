package com.orchestrator.platform.knowledgememoryruntime.observability;

public interface SearchPerformanceTelemetry {
    void record(String strategy, int resultCount);
}