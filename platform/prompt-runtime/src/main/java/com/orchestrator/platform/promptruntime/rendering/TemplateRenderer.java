package com.orchestrator.platform.promptruntime.rendering;

import com.orchestrator.platform.promptruntime.domain.model.PromptVariables;

public interface TemplateRenderer {
    String render(CompiledTemplate template, PromptVariables variables);
}