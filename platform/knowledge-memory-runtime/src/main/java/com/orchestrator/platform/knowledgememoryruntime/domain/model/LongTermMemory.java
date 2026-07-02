package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.util.List;

public record LongTermMemory(String memoryId, List<MemoryEntry> entries) {
    public LongTermMemory {
        entries = entries == null ? List.of() : List.copyOf(entries);
    }
}