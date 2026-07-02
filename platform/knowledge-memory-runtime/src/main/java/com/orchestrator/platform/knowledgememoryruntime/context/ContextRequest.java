package com.orchestrator.platform.knowledgememoryruntime.context;

import java.util.Map;

public record ContextRequest(
        String executionId,
        String tenantId,
        String userId,
        String query,
        Map<String, Object> workflowContext,
        Map<String, Object> toolContext,
        Map<String, Object> systemContext
) {
    public ContextRequest {
        workflowContext = workflowContext == null ? Map.of() : Map.copyOf(workflowContext);
        toolContext = toolContext == null ? Map.of() : Map.copyOf(toolContext);
        systemContext = systemContext == null ? Map.of() : Map.copyOf(systemContext);
    }
}