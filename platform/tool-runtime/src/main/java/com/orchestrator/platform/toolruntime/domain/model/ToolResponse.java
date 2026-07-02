package com.orchestrator.platform.toolruntime.domain.model;

import com.orchestrator.platform.toolruntime.message.ResponsePayload;

import java.util.Map;

public record ToolResponse(
        boolean success,
        ResponsePayload payload,
        String message,
        Map<String, String> metadata
) {
    public ToolResponse {
        metadata = metadata == null ? Map.of() : Map.copyOf(metadata);
    }
}