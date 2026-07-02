package com.orchestrator.platform.registry.integration.tool;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.Optional;

public interface ToolRuntimeAssetResolver {
    Optional<RegistryReference> resolveTool(RegistryReference reference);

    boolean verifyCompatibility(RegistryReference toolReference, String provider, String runtimeVersion);
}