package com.orchestrator.platform.promptruntime.runtime;

import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;

public interface TemplateCompositionStage {
    String compose(PromptDefinition definition);
}