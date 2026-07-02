package com.orchestrator.platform.toolruntime.validation;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.domain.model.ToolResponse;

public interface ResponseTransformer {
    ToolResponse transform(ToolRequest request, ToolResponse response);
}