package com.orchestrator.platform.distributedexecution;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersion;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersionStatus;
import com.orchestrator.platform.distributedexecution.coordinator.*;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CoordinatorFrameworkTest {

    @Test
    void shouldPlanAssignAndManageLease() {
        DefaultExecutionCoordinator coordinator = new DefaultExecutionCoordinator(
                new SimpleExecutionPlanner(),
                new SimpleExecutionPartitioner(),
                new SimpleExecutionRouter(),
                new SimpleExecutionBalancer());

        ExecutionId executionId = new ExecutionId("exec-1");
        ExecutionPlan plan = coordinator.plan(
                executionId,
                new WorkflowVersion(new Version(1, 0, 0), WorkflowVersionStatus.DRAFT, Instant.now(), List.of(), List.of()),
                Map.of("input", 1),
                new CoordinatorPolicy(Duration.ofSeconds(30), 10, 10)
        );
        ExecutionPlanItem item = new ExecutionPlanItem(new NodeId("node-1"), NodeType.DELAY, 1, Set.of("delay"));
        ExecutionAssignment assignment = coordinator.assign(plan, item);

        assertEquals(executionId, plan.executionId());
        assertEquals("node-1", assignment.nodeId().value());
        assertTrue(coordinator.acquireLease(executionId, "worker-a").isPresent());
    }
}