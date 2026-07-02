package com.orchestrator.platform.agentruntime.tool;

import java.util.Map;

public record ToolRequest(String toolId, Map<String, Object> arguments, ToolContext context) {
    public ToolRequest {
        arguments = arguments == null ? Map.of() : Map.copyOf(arguments);
    }
}