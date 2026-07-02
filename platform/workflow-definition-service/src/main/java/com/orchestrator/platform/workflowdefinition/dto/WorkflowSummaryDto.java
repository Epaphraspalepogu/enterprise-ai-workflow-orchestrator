package com.orchestrator.platform.workflowdefinition.dto;

import com.orchestrator.platform.coredomain.workflow.WorkflowStatus;

import java.time.Instant;
import java.util.Set;

public record WorkflowSummaryDto(
        String workflowId,
        String workspaceId,
        String name,
        WorkflowStatus status,
        String owner,
        Set<String> tags,
        Instant updatedAt
) {
}