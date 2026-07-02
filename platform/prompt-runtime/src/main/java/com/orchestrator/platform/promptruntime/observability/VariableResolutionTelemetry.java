package com.orchestrator.platform.promptruntime.observability;

public interface VariableResolutionTelemetry {
    void record(int variableCount);
}