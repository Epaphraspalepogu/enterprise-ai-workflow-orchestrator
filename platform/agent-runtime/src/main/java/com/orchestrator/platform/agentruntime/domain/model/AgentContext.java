package com.orchestrator.platform.agentruntime.domain.model;

import java.time.Instant;
import java.util.Map;

public record AgentContext(
        String executionId,
        String workflowId,
        String workflowVersion,
        String tenantId,
        String userId,
        String traceId,
        String correlationId,
        Map<String, Object> workflowVariables,
        Instant startedAt
) {
    public AgentContext {
        workflowVariables = workflowVariables == null ? Map.of() : Map.copyOf(workflowVariables);
    }
}