package com.orchestrator.platform.agentruntime.observability;

public interface TokenUsageTelemetry {
    void recordTokens(String provider, String modelId, long inputTokens, long outputTokens);
}