package com.orchestrator.platform.agentruntime.observability;

public interface CostTelemetry {
    void recordCost(String provider, String modelId, double amount);
}