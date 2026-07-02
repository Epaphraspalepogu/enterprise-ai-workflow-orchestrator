package com.orchestrator.platform.toolruntime.observability;

public interface CostTelemetry {
    void recordCost(String toolId, double amount);
}