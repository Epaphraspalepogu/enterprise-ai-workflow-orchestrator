package com.orchestrator.platform.distributedexecution.coordinator;

public final class SimpleExecutionBalancer implements ExecutionBalancer {
    @Override
    public ExecutionRoute rebalance(ExecutionRoute currentRoute, ExecutionPlanItem item) {
        return currentRoute;
    }
}