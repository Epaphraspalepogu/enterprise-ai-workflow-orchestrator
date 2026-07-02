package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.util.List;
import java.util.Map;

public record MemoryContext(
        List<MemoryEntry> memoryEntries,
        Map<String, Object> variables,
        String summary
) {
    public MemoryContext {
        memoryEntries = memoryEntries == null ? List.of() : List.copyOf(memoryEntries);
        variables = variables == null ? Map.of() : Map.copyOf(variables);
    }
}