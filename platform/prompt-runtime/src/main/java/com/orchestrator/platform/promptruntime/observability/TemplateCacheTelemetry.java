package com.orchestrator.platform.promptruntime.observability;

public interface TemplateCacheTelemetry {
    void record(boolean hit);
}