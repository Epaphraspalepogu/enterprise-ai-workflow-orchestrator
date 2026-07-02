package com.orchestrator.platform.knowledgememoryruntime.memory;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryKind;

import java.util.Map;

public record MemoryRequest(String executionId, MemoryKind kind, String query, Map<String, Object> filters) {
    public MemoryRequest {
        filters = filters == null ? Map.of() : Map.copyOf(filters);
    }
}