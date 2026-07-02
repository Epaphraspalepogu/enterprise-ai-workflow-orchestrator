package com.orchestrator.platform.distributedexecution.events;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;

import java.time.Instant;

public record CheckpointCreated(ExecutionId executionId, String checkpointId, Instant occurredAt) implements DistributedExecutionEvent {
    @Override
    public String eventName() {
        return "distributed.checkpoint.created";
    }
}