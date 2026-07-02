package com.orchestrator.platform.promptruntime.domain.model;

import java.util.Map;

public record PromptOutput(String renderedPrompt, Map<String, Object> resolvedVariables, long estimatedTokens) {
    public PromptOutput {
        resolvedVariables = resolvedVariables == null ? Map.of() : Map.copyOf(resolvedVariables);
    }
}