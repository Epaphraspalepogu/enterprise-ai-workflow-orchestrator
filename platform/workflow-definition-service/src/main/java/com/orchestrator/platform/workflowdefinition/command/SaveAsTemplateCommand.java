package com.orchestrator.platform.workflowdefinition.command;

public record SaveAsTemplateCommand(String workflowId, String templateId, String category, boolean favorite,
                                    boolean shared) {
}