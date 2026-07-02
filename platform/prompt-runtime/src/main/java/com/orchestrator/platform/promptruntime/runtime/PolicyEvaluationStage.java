package com.orchestrator.platform.promptruntime.runtime;

import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;
import com.orchestrator.platform.promptruntime.domain.model.PromptVariables;

public interface PolicyEvaluationStage {
    void evaluate(PromptDefinition definition, PromptVariables variables, String renderedPrompt);
}