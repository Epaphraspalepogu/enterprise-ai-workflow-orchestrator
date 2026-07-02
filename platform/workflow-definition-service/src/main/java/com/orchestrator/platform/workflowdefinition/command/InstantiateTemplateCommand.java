package com.orchestrator.platform.workflowdefinition.command;

public record InstantiateTemplateCommand(String templateId, String workflowId, String workspaceId) {
}