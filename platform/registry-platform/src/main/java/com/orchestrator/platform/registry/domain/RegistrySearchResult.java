package com.orchestrator.platform.registry.domain;

import java.util.List;

public record RegistrySearchResult<T>(
        List<RegistryEntry<T>> entries,
        int total,
        int offset,
        int limit
) {
    public RegistrySearchResult {
        entries = entries == null ? List.of() : List.copyOf(entries);
    }
}