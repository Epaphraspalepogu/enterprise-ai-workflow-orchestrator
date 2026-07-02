package com.orchestrator.platform.promptruntime.integration.agent;

import com.orchestrator.platform.agentruntime.prompt.PromptVersionResolver;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;

public final class AgentPromptVersionResolverBridge implements PromptVersionResolver {
    @Override
    public PromptReference resolveRuntimeReference(PromptReference sourceReference) {
        return sourceReference;
    }
}