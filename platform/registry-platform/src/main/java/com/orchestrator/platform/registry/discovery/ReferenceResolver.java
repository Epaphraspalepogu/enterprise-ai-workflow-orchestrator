package com.orchestrator.platform.registry.discovery;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.Optional;

public interface ReferenceResolver {
    Optional<RegistryReference> resolve(String expression);
}