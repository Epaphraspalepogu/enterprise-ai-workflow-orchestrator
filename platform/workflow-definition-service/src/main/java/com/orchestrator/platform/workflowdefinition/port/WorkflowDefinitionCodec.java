package com.orchestrator.platform.workflowdefinition.port;

import com.orchestrator.platform.workflowdefinition.dto.DefinitionFormat;
import com.orchestrator.platform.workflowdefinition.dto.WorkflowDetailsDto;

public interface WorkflowDefinitionCodec {
    String exportDefinition(WorkflowDetailsDto detailsDto, DefinitionFormat format);

    WorkflowDetailsDto importDefinition(String payload, DefinitionFormat format);
}