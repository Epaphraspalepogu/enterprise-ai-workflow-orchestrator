package com.orchestrator.platform.agentruntime.integration.registry;

import com.orchestrator.platform.agentruntime.prompt.PromptVersionResolver;
import com.orchestrator.platform.coredomain.valueobject.PromptId;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.registry.discovery.VersionResolver;
import com.orchestrator.platform.registry.domain.RegistryCategory;
import com.orchestrator.platform.registry.domain.RegistryReference;

public final class RegistryBackedPromptVersionResolver implements PromptVersionResolver {

    private final VersionResolver versionResolver;

    public RegistryBackedPromptVersionResolver(VersionResolver versionResolver) {
        this.versionResolver = versionResolver;
    }

    @Override
    public PromptReference resolveRuntimeReference(PromptReference sourceReference) {
        RegistryReference registryReference = new RegistryReference(
                sourceReference.promptId().value(),
                RegistryCategory.PROMPT,
                sourceReference.version(),
                null,
                null
        );
        return versionResolver.resolveVersion(registryReference)
                .map(resolved -> new PromptReference(new PromptId(resolved.assetId()), resolved.version()))
                .orElse(sourceReference);
    }
}