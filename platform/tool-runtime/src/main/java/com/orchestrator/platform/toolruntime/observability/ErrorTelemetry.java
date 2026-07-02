package com.orchestrator.platform.toolruntime.observability;

public interface ErrorTelemetry {
    void recordError(String toolId, String errorCode, String message);
}