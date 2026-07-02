package com.orchestrator.platform.agentruntime.prompt;

import com.orchestrator.platform.coredomain.valueobject.PromptReference;

public interface PromptResolver {
    PromptTemplate resolve(PromptReference reference);
}