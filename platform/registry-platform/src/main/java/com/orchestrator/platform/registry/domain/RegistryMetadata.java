package com.orchestrator.platform.registry.domain;

import java.time.Instant;
import java.util.Map;

public record RegistryMetadata(
        String name,
        String description,
        RegistryOwner owner,
        RegistryPermissions permissions,
        RegistryCategory category,
        RegistryTags tags,
        Instant createdAt,
        Instant updatedAt,
        Map<String, String> annotations
) {
    public RegistryMetadata {
        annotations = annotations == null ? Map.of() : Map.copyOf(annotations);
    }
}