package com.orchestrator.platform.promptruntime.runtime;

import com.orchestrator.platform.promptruntime.domain.model.PromptContext;
import com.orchestrator.platform.promptruntime.domain.model.PromptVariables;

public interface VariableResolutionStage {
    PromptVariables resolve(PromptVariables variables, PromptContext context);
}