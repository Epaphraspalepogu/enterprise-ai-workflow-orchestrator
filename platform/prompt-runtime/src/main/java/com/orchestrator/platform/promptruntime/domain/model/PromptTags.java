package com.orchestrator.platform.promptruntime.domain.model;

import java.util.Set;

public record PromptTags(Set<String> values) {
    public PromptTags {
        values = values == null ? Set.of() : Set.copyOf(values);
    }
}