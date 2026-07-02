package com.orchestrator.platform.agentruntime.integration.registry;

import com.orchestrator.platform.agentruntime.prompt.PromptResolver;
import com.orchestrator.platform.agentruntime.prompt.PromptTemplate;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.registry.registry.prompt.PromptRegistry;

public final class RegistryBackedPromptResolver implements PromptResolver {

    private final PromptRegistry<PromptTemplate> promptRegistry;

    public RegistryBackedPromptResolver(PromptRegistry<PromptTemplate> promptRegistry) {
        this.promptRegistry = promptRegistry;
    }

    @Override
    public PromptTemplate resolve(PromptReference reference) {
        return promptRegistry.resolve(reference);
    }
}