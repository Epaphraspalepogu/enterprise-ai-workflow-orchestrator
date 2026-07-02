package com.orchestrator.platform.distributedexecution.coordinator;

import java.util.List;

public final class SimpleExecutionPartitioner implements ExecutionPartitioner {
    @Override
    public List<ExecutionPlanItem> partition(ExecutionPlan plan, int maxPartitions) {
        return plan.items();
    }
}