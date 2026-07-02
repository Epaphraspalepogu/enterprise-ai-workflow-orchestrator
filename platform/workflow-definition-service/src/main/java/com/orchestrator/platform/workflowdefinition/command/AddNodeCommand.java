package com.orchestrator.platform.workflowdefinition.command;

import com.orchestrator.platform.coredomain.workflow.WorkflowNode;

public record AddNodeCommand(String workflowId, WorkflowNode node) {
}