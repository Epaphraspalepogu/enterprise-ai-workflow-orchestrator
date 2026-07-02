package com.orchestrator.platform.registry.domain;

import java.util.Map;
import java.util.Set;

public record RegistryFilter(
        Set<RegistryState> states,
        Set<RegistryCategory> categories,
        Set<String> tags,
        String ownerId,
        Map<String, String> metadata
) {
    public RegistryFilter {
        states = states == null ? Set.of() : Set.copyOf(states);
        categories = categories == null ? Set.of() : Set.copyOf(categories);
        tags = tags == null ? Set.of() : Set.copyOf(tags);
        metadata = metadata == null ? Map.of() : Map.copyOf(metadata);
    }
}