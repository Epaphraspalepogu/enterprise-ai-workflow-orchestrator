package com.orchestrator.platform.distributedexecution.monitoring;

public interface CheckpointFrequencyTelemetry {
    void recordCheckpoint(String executionId);
}