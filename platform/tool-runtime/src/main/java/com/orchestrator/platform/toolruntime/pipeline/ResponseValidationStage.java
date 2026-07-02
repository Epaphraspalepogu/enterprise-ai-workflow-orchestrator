package com.orchestrator.platform.toolruntime.pipeline;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.domain.model.ToolResponse;

public interface ResponseValidationStage {
    void validate(ToolRequest request, ToolResponse response);
}