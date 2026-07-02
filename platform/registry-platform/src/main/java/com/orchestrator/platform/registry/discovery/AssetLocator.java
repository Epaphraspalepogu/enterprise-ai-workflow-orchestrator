package com.orchestrator.platform.registry.discovery;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.Optional;

public interface AssetLocator {
    Optional<String> locate(RegistryReference reference);
}