package com.orchestrator.platform.workflowdefinition.command;

import com.orchestrator.platform.coredomain.workflow.WorkflowVariable;

public record CreateVariableCommand(String workflowId, WorkflowVariable variable) {
}