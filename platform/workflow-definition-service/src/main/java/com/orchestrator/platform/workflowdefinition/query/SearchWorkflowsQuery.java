package com.orchestrator.platform.workflowdefinition.query;

import com.orchestrator.platform.coredomain.workflow.WorkflowStatus;
import com.orchestrator.platform.coredomain.valueobject.Version;

import java.time.Instant;
import java.util.Set;

public record SearchWorkflowsQuery(
        String name,
        String owner,
        Set<String> tags,
        WorkflowStatus status,
        String workspaceId,
        Version version,
        Instant createdAfter,
        Instant createdBefore,
        String projectId
) {
}