package com.orchestrator.platform.distributedexecution.events;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;

import java.time.Instant;

public record ExecutionRetried(ExecutionId executionId, int attempt, Instant occurredAt) implements DistributedExecutionEvent {
    @Override
    public String eventName() {
        return "distributed.execution.retried";
    }
}