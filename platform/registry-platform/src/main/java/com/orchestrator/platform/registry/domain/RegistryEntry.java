package com.orchestrator.platform.registry.domain;

import java.util.List;

public record RegistryEntry<T>(
        RegistryReference reference,
        RegistryMetadata metadata,
        RegistryVersion version,
        RegistryState state,
        T asset,
        List<RegistryDependency> dependencies
) {
    public RegistryEntry {
        dependencies = dependencies == null ? List.of() : List.copyOf(dependencies);
    }
}