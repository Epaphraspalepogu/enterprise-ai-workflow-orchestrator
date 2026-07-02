package com.orchestrator.platform.distributedexecution.coordinator;

public interface ExecutionRouter {
    ExecutionRoute route(ExecutionPlanItem item);
}