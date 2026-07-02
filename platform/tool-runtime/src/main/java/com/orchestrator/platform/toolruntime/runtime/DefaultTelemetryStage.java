package com.orchestrator.platform.toolruntime.runtime;

import com.orchestrator.platform.toolruntime.domain.model.ToolExecutionResult;
import com.orchestrator.platform.toolruntime.observability.ToolRuntimeTelemetry;
import com.orchestrator.platform.toolruntime.pipeline.TelemetryStage;

public final class DefaultTelemetryStage implements TelemetryStage {

    private final ToolRuntimeTelemetry telemetry;

    public DefaultTelemetryStage(ToolRuntimeTelemetry telemetry) {
        this.telemetry = telemetry;
    }

    @Override
    public void emit(String toolId, String providerId, ToolExecutionResult result) {
        telemetry.record(toolId, providerId, result);
    }
}