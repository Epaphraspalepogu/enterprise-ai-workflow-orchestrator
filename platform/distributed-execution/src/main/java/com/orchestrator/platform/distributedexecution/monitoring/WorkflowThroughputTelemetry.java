package com.orchestrator.platform.distributedexecution.monitoring;

public interface WorkflowThroughputTelemetry {
    void recordWorkflowStarted();

    void recordWorkflowCompleted();
}