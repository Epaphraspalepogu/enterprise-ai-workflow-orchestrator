package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.time.Instant;
import java.util.List;

public record MemorySnapshot(String snapshotId, String memoryId, List<MemoryEntry> entries, Instant createdAt) {
    public MemorySnapshot {
        entries = entries == null ? List.of() : List.copyOf(entries);
    }
}