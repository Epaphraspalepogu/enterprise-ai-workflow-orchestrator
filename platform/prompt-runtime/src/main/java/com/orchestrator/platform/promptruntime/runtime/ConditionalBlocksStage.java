package com.orchestrator.platform.promptruntime.runtime;

import com.orchestrator.platform.promptruntime.domain.model.PromptVariables;

public interface ConditionalBlocksStage {
    String apply(String prompt, PromptVariables variables);
}