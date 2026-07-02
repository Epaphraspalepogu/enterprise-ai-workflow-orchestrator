package com.orchestrator.platform.registry.domain;

import java.util.Set;

public record RegistryTags(Set<String> values) {
    public RegistryTags {
        values = values == null ? Set.of() : Set.copyOf(values);
    }
}