package com.orchestrator.platform.promptruntime.validation;

import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;
import com.orchestrator.platform.promptruntime.domain.model.PromptVariables;

public interface PromptValidationRule {
    void validate(PromptDefinition definition, PromptVariables variables, String renderedPrompt);
}