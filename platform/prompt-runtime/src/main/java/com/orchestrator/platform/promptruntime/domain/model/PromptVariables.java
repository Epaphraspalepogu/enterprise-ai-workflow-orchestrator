package com.orchestrator.platform.promptruntime.domain.model;

import java.util.Map;

public record PromptVariables(Map<String, Object> values) {
    public PromptVariables {
        values = values == null ? Map.of() : Map.copyOf(values);
    }
}