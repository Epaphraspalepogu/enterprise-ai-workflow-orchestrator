package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.util.List;

public record ConversationMemory(String memoryId, List<MemoryEntry> entries) {
    public ConversationMemory {
        entries = entries == null ? List.of() : List.copyOf(entries);
    }
}