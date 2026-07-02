package com.orchestrator.platform.distributedexecution.coordinator;

public final class SimpleExecutionRouter implements ExecutionRouter {
    @Override
    public ExecutionRoute route(ExecutionPlanItem item) {
        int slot = Math.abs(item.nodeId().value().hashCode()) % 3;
        return new ExecutionRoute("worker-" + slot, "partition-" + slot, java.util.Set.of("default"));
    }
}