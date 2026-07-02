package com.orchestrator.platform.distributedexecution.coordinator;

public interface WorkflowDispatcher {
    ExecutionAssignment dispatch(ExecutionDispatchRequest request);
}