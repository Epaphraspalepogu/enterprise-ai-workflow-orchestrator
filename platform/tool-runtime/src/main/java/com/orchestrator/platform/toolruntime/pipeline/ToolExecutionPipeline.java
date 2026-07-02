package com.orchestrator.platform.toolruntime.pipeline;

import com.orchestrator.platform.toolruntime.domain.model.ToolExecutionResult;
import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;

public interface ToolExecutionPipeline {
    ToolExecutionResult execute(ToolRequest request);
}