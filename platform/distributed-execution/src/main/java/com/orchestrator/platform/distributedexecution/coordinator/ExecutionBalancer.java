package com.orchestrator.platform.distributedexecution.coordinator;

public interface ExecutionBalancer {
    ExecutionRoute rebalance(ExecutionRoute currentRoute, ExecutionPlanItem item);
}