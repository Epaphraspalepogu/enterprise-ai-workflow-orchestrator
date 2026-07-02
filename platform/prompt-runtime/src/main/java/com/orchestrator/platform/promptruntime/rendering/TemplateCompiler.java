package com.orchestrator.platform.promptruntime.rendering;

import com.orchestrator.platform.promptruntime.domain.model.PromptTemplate;

public interface TemplateCompiler {
    CompiledTemplate compile(PromptTemplate template);
}