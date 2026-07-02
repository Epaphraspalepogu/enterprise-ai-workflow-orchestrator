package com.orchestrator.platform.toolruntime.observability;

public interface ThroughputTelemetry {
    void increment(String toolId);
}