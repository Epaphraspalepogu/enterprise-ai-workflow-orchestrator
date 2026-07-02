package com.orchestrator.platform.registry.registry.workflow;

import java.util.Map;
import java.util.Set;

public record WorkflowAsset(
        String name,
        String description,
        String definitionFormat,
        String definitionPayload,
        Set<String> tags,
        Map<String, String> metadata
) {
    public WorkflowAsset {
        tags = tags == null ? Set.of() : Set.copyOf(tags);
        metadata = metadata == null ? Map.of() : Map.copyOf(metadata);
    }
}