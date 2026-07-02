package com.orchestrator.platform.distributedexecution.monitoring;

public interface WorkerUtilizationTelemetry {
    void recordUtilization(String workerId, double utilization);
}