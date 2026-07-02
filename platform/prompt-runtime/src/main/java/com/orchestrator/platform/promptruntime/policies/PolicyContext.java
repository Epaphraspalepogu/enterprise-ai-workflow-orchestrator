package com.orchestrator.platform.promptruntime.policies;

import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;
import com.orchestrator.platform.promptruntime.domain.model.PromptVariables;

public record PolicyContext(PromptDefinition definition, PromptVariables variables, String renderedPrompt) {
}