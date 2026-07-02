package com.orchestrator.platform.workflowdefinition.query;

import com.orchestrator.platform.workflowdefinition.dto.DefinitionFormat;

public record ExportWorkflowQuery(String workflowId, DefinitionFormat format) {
}