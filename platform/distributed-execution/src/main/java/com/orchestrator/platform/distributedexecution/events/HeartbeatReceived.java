package com.orchestrator.platform.distributedexecution.events;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;

import java.time.Instant;

public record HeartbeatReceived(ExecutionId executionId, String workerId, Instant occurredAt) implements DistributedExecutionEvent {
    @Override
    public String eventName() {
        return "distributed.heartbeat.received";
    }
}