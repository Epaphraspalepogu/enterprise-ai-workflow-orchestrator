package com.orchestrator.platform.executionengine.context;

import com.orchestrator.platform.coredomain.valueobject.EnvironmentName;
import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkflowId;

public record ExecutionMetadata(
        ExecutionId executionId,
        WorkflowId workflowId,
        Version workflowVersion,
        String correlationId,
        String traceId,
        String tenantId,
        String userId,
        EnvironmentName environment
) {
}