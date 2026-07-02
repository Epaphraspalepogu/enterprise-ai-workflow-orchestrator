package com.orchestrator.platform.promptruntime.domain.model;

import java.util.Map;

public record PromptMetadata(
        String promptId,
        String name,
        String owner,
        PromptCategory category,
        PromptTags tags,
        String description,
        Map<String, String> labels
) {
    public PromptMetadata {
        labels = labels == null ? Map.of() : Map.copyOf(labels);
    }
}