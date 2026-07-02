package com.orchestrator.platform.distributedexecution.events;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.NodeId;

import java.time.Instant;

public record WorkerAssigned(ExecutionId executionId, NodeId nodeId, String workerId, Instant occurredAt) implements DistributedExecutionEvent {
    @Override
    public String eventName() {
        return "distributed.worker.assigned";
    }
}