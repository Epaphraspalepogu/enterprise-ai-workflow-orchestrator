package com.orchestrator.platform.distributedexecution.coordinator;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersion;

import java.util.Map;

public interface ExecutionPlanner {
    ExecutionPlan createPlan(ExecutionId executionId, WorkflowVersion workflowVersion, Map<String, Object> inputs);
}