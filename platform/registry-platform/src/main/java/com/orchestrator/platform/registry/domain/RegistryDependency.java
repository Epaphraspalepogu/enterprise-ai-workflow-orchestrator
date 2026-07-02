package com.orchestrator.platform.registry.domain;

import com.orchestrator.platform.coredomain.valueobject.Version;

public record RegistryDependency(
        RegistryReference target,
        boolean required,
        Version minimumVersion,
        Version maximumVersion,
        String reason
) {
}