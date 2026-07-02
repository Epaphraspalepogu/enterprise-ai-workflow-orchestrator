package com.orchestrator.platform.toolruntime.domain.model;

import java.util.Map;
import java.util.Set;

public record ToolMetadata(
        String toolId,
        String name,
        String owner,
        String category,
        String version,
        Set<String> tags,
        Map<String, String> labels
) {
}