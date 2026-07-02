package com.orchestrator.platform.registry.integration.prompt;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.Optional;

public interface PromptRuntimeAssetResolver {
    Optional<RegistryReference> resolvePromptTemplate(RegistryReference reference);
}