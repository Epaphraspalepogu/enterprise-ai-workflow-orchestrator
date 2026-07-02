package com.orchestrator.platform.workflowdefinition.command;

import com.orchestrator.platform.coredomain.workflow.WorkflowEdge;

public record AddEdgeCommand(String workflowId, WorkflowEdge edge) {
}