package com.orchestrator.platform.distributedexecution.coordinator;

import com.orchestrator.platform.coredomain.valueobject.NodeId;

import java.time.Instant;

public final class NoOpWorkflowDispatcher implements WorkflowDispatcher {
    @Override
    public ExecutionAssignment dispatch(ExecutionDispatchRequest request) {
        return new ExecutionAssignment(request.executionId(), request.nodeId(), request.workerId(), "partition-default", Instant.now());
    }
}