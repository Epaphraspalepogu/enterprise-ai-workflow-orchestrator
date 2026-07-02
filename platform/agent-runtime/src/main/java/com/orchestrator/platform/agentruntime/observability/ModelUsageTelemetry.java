package com.orchestrator.platform.agentruntime.observability;

public interface ModelUsageTelemetry {
    void recordModelUsage(String provider, String modelId);
}