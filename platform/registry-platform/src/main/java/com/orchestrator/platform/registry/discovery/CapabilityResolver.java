package com.orchestrator.platform.registry.discovery;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.Set;

public interface CapabilityResolver {
    Set<String> resolveCapabilities(RegistryReference reference);
}