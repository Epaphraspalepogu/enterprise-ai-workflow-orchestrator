package com.orchestrator.platform.workflowdefinition.command;

import com.orchestrator.platform.coredomain.workflow.WorkflowEdge;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowTrigger;

import java.util.List;

public record CreateWorkflowCommand(
        String workflowId,
        String workspaceId,
        String name,
        String description,
        WorkflowTrigger trigger,
        List<WorkflowNode> nodes,
        List<WorkflowEdge> edges
) {
}