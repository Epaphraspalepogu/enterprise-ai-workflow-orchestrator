package com.orchestrator.platform.toolruntime.runtime;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.domain.model.ToolResponse;
import com.orchestrator.platform.toolruntime.pipeline.ToolExecutionStage;
import com.orchestrator.platform.toolruntime.providers.ToolProvider;

public final class DefaultToolExecutionStage implements ToolExecutionStage {
    @Override
    public ToolResponse execute(ToolProvider provider, ToolRequest request) {
        return provider.execute(request);
    }
}