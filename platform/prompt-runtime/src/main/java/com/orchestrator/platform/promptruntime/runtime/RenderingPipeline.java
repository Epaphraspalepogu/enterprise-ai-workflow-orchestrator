package com.orchestrator.platform.promptruntime.runtime;

import com.orchestrator.platform.promptruntime.domain.model.PromptContext;
import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;
import com.orchestrator.platform.promptruntime.domain.model.PromptOutput;
import com.orchestrator.platform.promptruntime.domain.model.PromptVariables;

public interface RenderingPipeline {
    PromptOutput render(PromptDefinition definition, PromptVariables variables, PromptContext context);
}