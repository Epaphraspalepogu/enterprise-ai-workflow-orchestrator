package com.orchestrator.platform.toolruntime.pipeline;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;

public interface AuthorizationStage {
    void authorize(ToolRequest request);
}