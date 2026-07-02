package com.orchestrator.platform.agentruntime.tool;

import java.util.Map;

public record ToolResponse(boolean success, Map<String, Object> output, String message) {
    public ToolResponse {
        output = output == null ? Map.of() : Map.copyOf(output);
    }
}