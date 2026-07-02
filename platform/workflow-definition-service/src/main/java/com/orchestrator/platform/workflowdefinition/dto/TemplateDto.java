package com.orchestrator.platform.workflowdefinition.dto;

import java.time.Instant;
import java.util.Set;

public record TemplateDto(
        String templateId,
        String workflowId,
        String name,
        String category,
        boolean favorite,
        boolean shared,
        Set<String> tags,
        Instant createdAt,
        WorkflowDetailsDto source
) {
}