package com.orchestrator.platform.promptruntime.rendering;

import com.orchestrator.platform.promptruntime.domain.model.PromptContext;
import com.orchestrator.platform.promptruntime.domain.model.PromptVariables;

public interface VariableResolver {
    PromptVariables resolve(PromptVariables variables, PromptContext context);
}