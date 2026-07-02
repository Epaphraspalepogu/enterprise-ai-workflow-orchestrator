package com.orchestrator.platform.promptruntime.rendering;

import com.orchestrator.platform.promptruntime.domain.model.PromptTemplate;

public interface TemplateEngine {
    String engineType();

    CompiledTemplate compile(PromptTemplate template);
}