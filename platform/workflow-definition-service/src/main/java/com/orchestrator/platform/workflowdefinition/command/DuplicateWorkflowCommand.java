package com.orchestrator.platform.workflowdefinition.command;

public record DuplicateWorkflowCommand(String workflowId, String duplicatedWorkflowId) {
}