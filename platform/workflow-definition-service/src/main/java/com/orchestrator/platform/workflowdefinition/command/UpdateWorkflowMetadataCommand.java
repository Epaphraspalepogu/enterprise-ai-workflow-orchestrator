package com.orchestrator.platform.workflowdefinition.command;

import java.util.Map;

public record UpdateWorkflowMetadataCommand(String workflowId, String name, String description,
                                            Map<String, String> metadata) {
}