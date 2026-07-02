package com.orchestrator.platform.distributedexecution.events;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.NodeId;

import java.time.Instant;

public record NodeCompleted(ExecutionId executionId, NodeId nodeId, Instant occurredAt) implements DistributedExecutionEvent {
    @Override
    public String eventName() {
        return "distributed.node.completed";
    }
}