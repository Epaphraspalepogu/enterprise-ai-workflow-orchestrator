package com.orchestrator.platform.registry.discovery;

import com.orchestrator.platform.registry.domain.RegistryReference;

public interface CompatibilityChecker {
    boolean isCompatible(RegistryReference source, RegistryReference target);
}