package com.orchestrator.platform.knowledgememoryruntime.memory;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryEntry;

import java.util.List;

public record MemoryResponse(List<MemoryEntry> entries) {
    public MemoryResponse {
        entries = entries == null ? List.of() : List.copyOf(entries);
    }
}