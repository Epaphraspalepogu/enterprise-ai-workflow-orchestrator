package com.orchestrator.platform.registry.domain;

import com.orchestrator.platform.coredomain.valueobject.Version;

import java.time.Instant;

public record RegistryVersion(
        Version value,
        Instant createdAt,
        String createdBy,
        boolean published,
        boolean deprecated
) {
}