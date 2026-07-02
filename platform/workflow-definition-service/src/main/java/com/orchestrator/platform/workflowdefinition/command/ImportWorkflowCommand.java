package com.orchestrator.platform.workflowdefinition.command;

import com.orchestrator.platform.workflowdefinition.dto.DefinitionFormat;

public record ImportWorkflowCommand(String content, DefinitionFormat format) {
}