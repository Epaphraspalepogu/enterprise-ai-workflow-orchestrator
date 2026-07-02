package com.orchestrator.platform.toolruntime.domain.model;

import java.time.Instant;
import java.util.Map;

public record ToolExecutionContext(
        String executionId,
        String workflowId,
        String nodeId,
        String tenantId,
        String userId,
        String traceId,
        String correlationId,
        Map<String, Object> variables,
        Instant startedAt
) {
    public ToolExecutionContext {
        variables = variables == null ? Map.of() : Map.copyOf(variables);
    }
}