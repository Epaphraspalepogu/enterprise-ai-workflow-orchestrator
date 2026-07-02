package com.orchestrator.platform.distributedexecution.coordinator;

import java.util.List;

public interface ExecutionPartitioner {
    List<ExecutionPlanItem> partition(ExecutionPlan plan, int maxPartitions);
}