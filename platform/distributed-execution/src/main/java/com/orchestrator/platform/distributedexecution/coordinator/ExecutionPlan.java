package com.orchestrator.platform.distributedexecution.coordinator;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersion;

import java.util.List;

public record ExecutionPlan(ExecutionId executionId, WorkflowVersion workflowVersion, List<ExecutionPlanItem> items) {
    public ExecutionPlan {
        items = items == null ? List.of() : List.copyOf(items);
    }
}