package com.orchestrator.platform.registry.domain;

import java.time.Instant;
import java.util.List;

public record RegistrySnapshot<T>(
        Instant capturedAt,
        String capturedBy,
        RegistryStatistics statistics,
        List<RegistryEntry<T>> entries
) {
    public RegistrySnapshot {
        entries = entries == null ? List.of() : List.copyOf(entries);
    }
}