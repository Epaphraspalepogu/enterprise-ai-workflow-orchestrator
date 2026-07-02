package com.orchestrator.platform.distributedexecution.coordinator;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersion;

import java.util.Map;

public final class SimpleExecutionPlanner implements ExecutionPlanner {
    @Override
    public ExecutionPlan createPlan(ExecutionId executionId, WorkflowVersion workflowVersion, Map<String, Object> inputs) {
        return new ExecutionPlan(
                executionId,
                workflowVersion,
                workflowVersion.nodes().stream()
                        .map(node -> new ExecutionPlanItem(node.nodeId(), node.type(), 0, java.util.Set.of(node.type().name().toLowerCase())))
                        .toList()
        );
    }
}