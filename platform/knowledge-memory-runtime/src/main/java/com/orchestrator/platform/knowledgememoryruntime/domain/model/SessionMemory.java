package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.util.List;

public record SessionMemory(String sessionId, List<MemoryEntry> entries) {
    public SessionMemory {
        entries = entries == null ? List.of() : List.copyOf(entries);
    }
}