package com.orchestrator.platform.agentruntime.observability;

public interface ToolUsageTelemetry {
    void recordToolUsage(String toolId, boolean success);
}