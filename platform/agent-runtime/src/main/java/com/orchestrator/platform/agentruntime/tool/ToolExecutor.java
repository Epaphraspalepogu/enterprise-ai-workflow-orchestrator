package com.orchestrator.platform.agentruntime.tool;

public interface ToolExecutor {
    ToolResponse execute(ToolRequest request);
}