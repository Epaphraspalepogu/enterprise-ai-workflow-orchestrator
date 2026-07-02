package com.orchestrator.platform.promptruntime.runtime;

import com.orchestrator.platform.promptruntime.domain.model.PromptContext;
import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;
import com.orchestrator.platform.promptruntime.domain.model.PromptOutput;
import com.orchestrator.platform.promptruntime.domain.model.PromptVariables;

public final class DefaultPromptRuntime implements PromptRuntime {

    private final RenderingPipeline renderingPipeline;

    public DefaultPromptRuntime(RenderingPipeline renderingPipeline) {
        this.renderingPipeline = renderingPipeline;
    }

    @Override
    public PromptOutput render(PromptDefinition definition, PromptVariables variables, PromptContext context) {
        return renderingPipeline.render(definition, variables, context);
    }
}