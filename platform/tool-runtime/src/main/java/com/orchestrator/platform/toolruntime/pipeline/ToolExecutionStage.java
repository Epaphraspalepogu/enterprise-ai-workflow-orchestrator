package com.orchestrator.platform.toolruntime.pipeline;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.domain.model.ToolResponse;
import com.orchestrator.platform.toolruntime.providers.ToolProvider;

public interface ToolExecutionStage {
    ToolResponse execute(ToolProvider provider, ToolRequest request);
}