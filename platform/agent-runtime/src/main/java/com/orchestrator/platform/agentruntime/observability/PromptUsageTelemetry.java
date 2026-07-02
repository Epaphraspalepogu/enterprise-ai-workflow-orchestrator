package com.orchestrator.platform.agentruntime.observability;

public interface PromptUsageTelemetry {
    void recordPromptUsage(String promptId, String version);
}