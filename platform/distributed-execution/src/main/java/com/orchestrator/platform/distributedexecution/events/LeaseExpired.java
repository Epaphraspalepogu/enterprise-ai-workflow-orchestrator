package com.orchestrator.platform.distributedexecution.events;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;

import java.time.Instant;

public record LeaseExpired(ExecutionId executionId, String leaseId, Instant occurredAt) implements DistributedExecutionEvent {
    @Override
    public String eventName() {
        return "distributed.lease.expired";
    }
}