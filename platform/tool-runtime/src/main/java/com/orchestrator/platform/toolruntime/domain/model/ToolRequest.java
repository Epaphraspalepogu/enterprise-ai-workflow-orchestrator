package com.orchestrator.platform.toolruntime.domain.model;

import com.orchestrator.platform.toolruntime.message.RequestPayload;

import java.util.Map;

public record ToolRequest(
        ToolDefinition definition,
        ToolExecutionContext context,
        ToolParameters parameters,
        RequestPayload payload,
        Map<String, String> headers
) {
    public ToolRequest {
        headers = headers == null ? Map.of() : Map.copyOf(headers);
    }
}