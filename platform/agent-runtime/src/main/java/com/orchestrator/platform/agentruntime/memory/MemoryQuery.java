package com.orchestrator.platform.agentruntime.memory;

import java.util.Map;

public record MemoryQuery(String executionId, MemoryType type, String queryText, Map<String, Object> filters) {
    public MemoryQuery {
        filters = filters == null ? Map.of() : Map.copyOf(filters);
    }
}