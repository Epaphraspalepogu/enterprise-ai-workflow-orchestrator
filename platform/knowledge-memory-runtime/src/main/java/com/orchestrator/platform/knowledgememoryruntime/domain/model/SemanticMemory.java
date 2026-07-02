package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.util.List;

public record SemanticMemory(String memoryId, List<MemoryEntry> entries) {
    public SemanticMemory {
        entries = entries == null ? List.of() : List.copyOf(entries);
    }
}