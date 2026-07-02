package com.orchestrator.platform.toolruntime.execution;

import com.orchestrator.platform.toolruntime.domain.model.ToolExecutionContext;
import com.orchestrator.platform.executionengine.context.ExecutionContext;

import java.time.Instant;

public final class ExecutionContextMapper {
    public ToolExecutionContext map(ExecutionContext executionContext, String nodeId) {
        return new ToolExecutionContext(
                executionContext.metadata().executionId().value(),
                executionContext.metadata().workflowId().value(),
                nodeId,
                executionContext.metadata().tenantId(),
                executionContext.metadata().userId(),
                executionContext.metadata().traceId(),
                executionContext.metadata().correlationId(),
                executionContext.variables(),
                Instant.now()
        );
    }
}