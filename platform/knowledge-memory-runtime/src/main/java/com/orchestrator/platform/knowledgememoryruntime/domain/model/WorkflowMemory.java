package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.util.List;

public record WorkflowMemory(String memoryId, List<MemoryEntry> entries) {
    public WorkflowMemory {
        entries = entries == null ? List.of() : List.copyOf(entries);
    }
}