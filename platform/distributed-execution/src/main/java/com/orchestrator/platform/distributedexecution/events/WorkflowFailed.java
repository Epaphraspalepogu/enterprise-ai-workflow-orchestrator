package com.orchestrator.platform.distributedexecution.events;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;

import java.time.Instant;

public record WorkflowFailed(ExecutionId executionId, Instant occurredAt, String reason) implements DistributedExecutionEvent {
    @Override
    public String eventName() {
        return "distributed.workflow.failed";
    }
}