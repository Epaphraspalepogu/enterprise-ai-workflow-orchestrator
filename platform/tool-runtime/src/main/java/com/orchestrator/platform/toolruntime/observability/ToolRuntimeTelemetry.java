package com.orchestrator.platform.toolruntime.observability;

import com.orchestrator.platform.toolruntime.domain.model.ToolExecutionResult;

public interface ToolRuntimeTelemetry {
    void record(String toolId, String providerId, ToolExecutionResult result);
}