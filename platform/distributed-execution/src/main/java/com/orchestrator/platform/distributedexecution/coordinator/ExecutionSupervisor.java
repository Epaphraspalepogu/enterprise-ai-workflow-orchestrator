package com.orchestrator.platform.distributedexecution.coordinator;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;

public interface ExecutionSupervisor {
    void supervise(ExecutionId executionId);

    void cancel(ExecutionId executionId, String reason);
}