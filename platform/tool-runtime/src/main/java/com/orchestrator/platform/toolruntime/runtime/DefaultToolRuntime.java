package com.orchestrator.platform.toolruntime.runtime;

import com.orchestrator.platform.toolruntime.domain.model.ToolExecutionResult;
import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.pipeline.ToolExecutionPipeline;

public final class DefaultToolRuntime implements ToolRuntime {

    private final ToolExecutionPipeline pipeline;

    public DefaultToolRuntime(ToolExecutionPipeline pipeline) {
        this.pipeline = pipeline;
    }

    @Override
    public ToolExecutionResult execute(ToolRequest request) {
        return pipeline.execute(request);
    }
}