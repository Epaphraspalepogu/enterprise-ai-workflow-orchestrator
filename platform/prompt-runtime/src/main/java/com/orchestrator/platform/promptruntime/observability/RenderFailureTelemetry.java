package com.orchestrator.platform.promptruntime.observability;

public interface RenderFailureTelemetry {
    void record(String reason);
}