package com.orchestrator.platform.distributedexecution.coordinator;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersion;

import java.util.Map;
import java.util.Optional;

public interface ExecutionCoordinator {
    ExecutionPlan plan(ExecutionId executionId, WorkflowVersion workflowVersion, Map<String, Object> inputs, CoordinatorPolicy policy);

    ExecutionAssignment assign(ExecutionPlan plan, ExecutionPlanItem item);

    void heartbeat(ExecutionHeartbeat heartbeat);

    Optional<ExecutionLease> acquireLease(ExecutionId executionId, String ownerId);

    void releaseLease(ExecutionLease lease);
}