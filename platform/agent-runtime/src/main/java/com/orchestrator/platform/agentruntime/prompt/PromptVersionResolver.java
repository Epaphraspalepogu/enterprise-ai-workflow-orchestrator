package com.orchestrator.platform.agentruntime.prompt;

import com.orchestrator.platform.coredomain.valueobject.PromptReference;

public interface PromptVersionResolver {
    PromptReference resolveRuntimeReference(PromptReference sourceReference);
}