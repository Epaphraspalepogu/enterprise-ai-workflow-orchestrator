package com.orchestrator.platform.workflowdefinition.dto;

import com.orchestrator.platform.coredomain.workflow.WorkflowEdge;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowStatus;
import com.orchestrator.platform.coredomain.workflow.WorkflowTrigger;
import com.orchestrator.platform.coredomain.workflow.WorkflowVariable;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;

public record WorkflowDetailsDto(
        String workflowId,
        String workspaceId,
        String name,
        String description,
        WorkflowStatus status,
        boolean enabled,
        WorkflowTrigger trigger,
        Map<String, WorkflowVariable> variables,
        Map<String, String> metadata,
        List<WorkflowNode> nodes,
        List<WorkflowEdge> edges,
        Set<String> tags,
        String owner,
        String updatedBy,
        Instant updatedAt
) {
}