package com.orchestrator.platform.promptruntime.observability;

public interface PromptVersionTelemetry {
    void recordVersion(String promptId, String version);
}