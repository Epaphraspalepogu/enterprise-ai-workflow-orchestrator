package com.orchestrator.platform.toolruntime.pipeline;

import com.orchestrator.platform.toolruntime.domain.model.ToolExecutionResult;

public interface TelemetryStage {
    void emit(String toolId, String providerId, ToolExecutionResult result);
}