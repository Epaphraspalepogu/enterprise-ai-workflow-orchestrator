package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.time.Instant;
import java.util.Map;
import java.util.Set;

public record MemoryEntry(
        String entryId,
        MemoryKind kind,
        Map<String, Object> content,
        Set<String> tags,
        Instant createdAt,
        Instant updatedAt,
        MemoryStatus status
) {
    public MemoryEntry {
        content = content == null ? Map.of() : Map.copyOf(content);
        tags = tags == null ? Set.of() : Set.copyOf(tags);
    }
}