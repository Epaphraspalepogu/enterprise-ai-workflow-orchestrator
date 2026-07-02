package com.orchestrator.platform.workflowdefinition.command;

import com.orchestrator.platform.coredomain.workflow.WorkflowNode;

public record UpdateNodeCommand(String workflowId, WorkflowNode node) {
}