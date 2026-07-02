package com.orchestrator.platform.knowledgememoryruntime.execution;

import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.knowledgememoryruntime.context.ContextRequest;

import java.util.Map;

public final class ExecutionContextMapper {
    public ContextRequest map(ExecutionContext context, String query) {
        return new ContextRequest(
                context.metadata().executionId().value(),
                context.metadata().tenantId(),
                context.metadata().userId(),
                query,
                context.variables(),
                Map.of(),
                Map.of("traceId", context.metadata().traceId(), "correlationId", context.metadata().correlationId())
        );
    }
}