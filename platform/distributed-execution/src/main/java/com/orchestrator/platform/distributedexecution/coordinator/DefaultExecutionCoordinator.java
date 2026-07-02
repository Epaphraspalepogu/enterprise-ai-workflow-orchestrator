package com.orchestrator.platform.distributedexecution.coordinator;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersion;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;

public final class DefaultExecutionCoordinator implements ExecutionCoordinator {

    private final ExecutionPlanner planner;
    private final ExecutionPartitioner partitioner;
    private final ExecutionRouter router;
    private final ExecutionBalancer balancer;

    public DefaultExecutionCoordinator(ExecutionPlanner planner,
                                       ExecutionPartitioner partitioner,
                                       ExecutionRouter router,
                                       ExecutionBalancer balancer) {
        this.planner = planner;
        this.partitioner = partitioner;
        this.router = router;
        this.balancer = balancer;
    }

    @Override
    public ExecutionPlan plan(ExecutionId executionId, WorkflowVersion workflowVersion, Map<String, Object> inputs, CoordinatorPolicy policy) {
        ExecutionPlan draft = planner.createPlan(executionId, workflowVersion, inputs);
        return new ExecutionPlan(draft.executionId(), draft.workflowVersion(), partitioner.partition(draft, policy.maxPlanPartitions()));
    }

    @Override
    public ExecutionAssignment assign(ExecutionPlan plan, ExecutionPlanItem item) {
        ExecutionRoute route = balancer.rebalance(router.route(item), item);
        return new ExecutionAssignment(plan.executionId(), item.nodeId(), route.workerId(), route.partitionId(), Instant.now());
    }

    @Override
    public void heartbeat(ExecutionHeartbeat heartbeat) {
        // No-op contract-level default implementation.
    }

    @Override
    public Optional<ExecutionLease> acquireLease(ExecutionId executionId, String ownerId) {
        return Optional.of(new ExecutionLease(executionId, executionId.value() + "-lease", ownerId, Instant.now(), java.time.Duration.ofSeconds(30)));
    }

    @Override
    public void releaseLease(ExecutionLease lease) {
        // No-op contract-level default implementation.
    }
}