package com.orchestrator.platform.distributedexecution.events;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.NodeId;

import java.time.Instant;

public record NodeFailed(ExecutionId executionId, NodeId nodeId, Instant occurredAt, String reason) implements DistributedExecutionEvent {
    @Override
    public String eventName() {
        return "distributed.node.failed";
    }
}