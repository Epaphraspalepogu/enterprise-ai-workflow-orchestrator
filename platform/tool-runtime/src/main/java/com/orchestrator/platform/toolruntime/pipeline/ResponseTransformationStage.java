package com.orchestrator.platform.toolruntime.pipeline;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.domain.model.ToolResponse;

public interface ResponseTransformationStage {
    ToolResponse transform(ToolRequest request, ToolResponse response);
}