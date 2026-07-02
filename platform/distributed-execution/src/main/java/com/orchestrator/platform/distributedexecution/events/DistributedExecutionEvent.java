package com.orchestrator.platform.distributedexecution.events;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;

import java.time.Instant;

public interface DistributedExecutionEvent {
    String eventName();

    ExecutionId executionId();

    Instant occurredAt();
}