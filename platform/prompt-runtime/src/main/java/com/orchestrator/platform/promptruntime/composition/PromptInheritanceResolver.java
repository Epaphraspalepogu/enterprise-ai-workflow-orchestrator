package com.orchestrator.platform.promptruntime.composition;

import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;

public interface PromptInheritanceResolver {
    PromptDefinition resolve(PromptDefinition definition);
}