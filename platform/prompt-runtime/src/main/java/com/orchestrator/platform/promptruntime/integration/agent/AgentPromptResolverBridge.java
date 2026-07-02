package com.orchestrator.platform.promptruntime.integration.agent;

import com.orchestrator.platform.agentruntime.prompt.PromptResolver;
import com.orchestrator.platform.agentruntime.prompt.PromptTemplate;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.promptruntime.registry.PromptRegistry;

public final class AgentPromptResolverBridge implements PromptResolver {

    private final PromptRegistry promptRegistry;

    public AgentPromptResolverBridge(PromptRegistry promptRegistry) {
        this.promptRegistry = promptRegistry;
    }

    @Override
    public PromptTemplate resolve(PromptReference reference) {
        var definition = promptRegistry.resolve(reference);
        return new PromptTemplate(definition.template().templateId(), definition.template().source(), definition.activeVersion().version().toString());
    }
}