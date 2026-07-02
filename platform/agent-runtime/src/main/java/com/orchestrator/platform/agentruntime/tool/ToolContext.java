package com.orchestrator.platform.agentruntime.tool;

import java.util.Map;

public record ToolContext(String executionId, String nodeId, Map<String, Object> variables) {
    public ToolContext {
        variables = variables == null ? Map.of() : Map.copyOf(variables);
    }
}