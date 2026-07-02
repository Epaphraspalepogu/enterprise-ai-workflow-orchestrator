package com.orchestrator.platform.workflowdefinition.command;

public record DeleteVariableCommand(String workflowId, String variableName) {
}