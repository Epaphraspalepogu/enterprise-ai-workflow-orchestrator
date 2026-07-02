package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.util.List;

public record WorkingMemory(String memoryId, List<MemoryEntry> entries) {
    public WorkingMemory {
        entries = entries == null ? List.of() : List.copyOf(entries);
    }
}