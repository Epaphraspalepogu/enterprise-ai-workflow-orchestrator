package com.orchestrator.platform.registry.discovery;

import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.Optional;

public interface VersionResolver {
    Optional<RegistryReference> resolveVersion(RegistryReference reference);

    Optional<RegistryReference> resolveLatest(String assetId);

    Optional<RegistryReference> resolveCompatible(String assetId, Version minimumVersion);
}