package com.orchestrator.platform.distributedexecution.monitoring;

import com.orchestrator.platform.distributedexecution.worker.WorkerHealth;

public interface WorkerHealthTelemetry {
    void recordHealth(String workerId, WorkerHealth health);
}