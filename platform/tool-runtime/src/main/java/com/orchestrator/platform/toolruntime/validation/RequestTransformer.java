package com.orchestrator.platform.toolruntime.validation;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;

public interface RequestTransformer {
    ToolRequest transform(ToolRequest request);
}