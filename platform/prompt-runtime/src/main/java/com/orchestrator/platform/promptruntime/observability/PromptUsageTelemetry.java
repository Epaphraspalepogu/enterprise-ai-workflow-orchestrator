package com.orchestrator.platform.promptruntime.observability;

public interface PromptUsageTelemetry {
    void recordUsage(String promptId, String version);
}