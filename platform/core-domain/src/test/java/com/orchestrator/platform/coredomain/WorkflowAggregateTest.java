package com.orchestrator.platform.coredomain;

import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.valueobject.UserId;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkflowId;
import com.orchestrator.platform.coredomain.valueobject.WorkspaceId;
import com.orchestrator.platform.coredomain.workflow.WorkflowAggregate;
import com.orchestrator.platform.coredomain.workflow.WorkflowEdge;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowNodeConfiguration;
import com.orchestrator.platform.coredomain.workflow.WorkflowTrigger;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WorkflowAggregateTest {

    @Test
    void workflowShouldCreateVersionAndPublish() {
        WorkflowAggregate workflow = DomainFixtures.minimalWorkflow();
        Version version = new Version(1, 0, 0);

        workflow.createVersion(version, new UserId("user_2"), Instant.now());
        workflow.publish(version, new UserId("user_2"), Instant.now());

        assertEquals(1, workflow.versions().size());
        assertEquals("PUBLISHED", workflow.status().name());
    }

    @Test
    void workflowMustHaveSingleStartNode() {
        WorkflowNode start1 = new WorkflowNode(new NodeId("n_start1"), NodeType.START, "Start 1",
                new WorkflowNodeConfiguration.StartNodeConfiguration());
        WorkflowNode start2 = new WorkflowNode(new NodeId("n_start2"), NodeType.START, "Start 2",
                new WorkflowNodeConfiguration.StartNodeConfiguration());
        WorkflowNode end = new WorkflowNode(new NodeId("n_end"), NodeType.END, "End",
                new WorkflowNodeConfiguration.EndNodeConfiguration());

        assertThrows(IllegalStateException.class, () -> new WorkflowAggregate(
                new WorkflowId("wf_invalid"),
                new WorkspaceId("ws_1"),
                "Invalid Workflow",
                "invalid",
                new WorkflowTrigger(com.orchestrator.platform.coredomain.valueobject.TriggerType.MANUAL,
                        new com.orchestrator.platform.coredomain.valueobject.Expression("true")),
                List.of(start1, start2, end),
                List.of(),
                new UserId("owner"),
                new UserId("owner"),
                Instant.now()
        ));
    }

    @Test
    void workflowMustRejectDuplicateNodeIds() {
        WorkflowNode start = new WorkflowNode(new NodeId("n_dup"), NodeType.START, "Start",
                new WorkflowNodeConfiguration.StartNodeConfiguration());
        WorkflowNode end = new WorkflowNode(new NodeId("n_dup"), NodeType.END, "End",
                new WorkflowNodeConfiguration.EndNodeConfiguration());

        assertThrows(IllegalStateException.class, () -> new WorkflowAggregate(
                new WorkflowId("wf_invalid2"),
                new WorkspaceId("ws_1"),
                "Invalid Workflow",
                "invalid",
                new WorkflowTrigger(com.orchestrator.platform.coredomain.valueobject.TriggerType.MANUAL,
                        new com.orchestrator.platform.coredomain.valueobject.Expression("true")),
                List.of(start, end),
                List.of(),
                new UserId("owner"),
                new UserId("owner"),
                Instant.now()
        ));
    }

    @Test
    void cyclesMustOnlyBeInLoopNodes() {
        WorkflowNode start = new WorkflowNode(new NodeId("n_start"), NodeType.START, "Start",
                new WorkflowNodeConfiguration.StartNodeConfiguration());
        WorkflowNode tool = new WorkflowNode(new NodeId("n_tool"), NodeType.TOOL, "Tool",
                new WorkflowNodeConfiguration.ToolNodeConfiguration(null, null,
                        new com.orchestrator.platform.coredomain.valueobject.RetryPolicy(1, java.time.Duration.ZERO,
                                com.orchestrator.platform.coredomain.valueobject.RetryPolicy.BackoffMode.FIXED),
                        new com.orchestrator.platform.coredomain.valueobject.Timeout(java.time.Duration.ofSeconds(1))));
        WorkflowNode end = new WorkflowNode(new NodeId("n_end"), NodeType.END, "End",
                new WorkflowNodeConfiguration.EndNodeConfiguration());

        List<WorkflowEdge> edges = List.of(
                new WorkflowEdge(start.nodeId(), tool.nodeId(), new com.orchestrator.platform.coredomain.valueobject.Expression("true"), "a", 0),
                new WorkflowEdge(tool.nodeId(), start.nodeId(), new com.orchestrator.platform.coredomain.valueobject.Expression("true"), "b", 0),
                new WorkflowEdge(tool.nodeId(), end.nodeId(), new com.orchestrator.platform.coredomain.valueobject.Expression("true"), "c", 0)
        );

        assertThrows(IllegalStateException.class, () -> new WorkflowAggregate(
                new WorkflowId("wf_cycle"),
                new WorkspaceId("ws_1"),
                "Cycle Workflow",
                "invalid cycle",
                new WorkflowTrigger(com.orchestrator.platform.coredomain.valueobject.TriggerType.MANUAL,
                        new com.orchestrator.platform.coredomain.valueobject.Expression("true")),
                List.of(start, tool, end),
                edges,
                new UserId("owner"),
                new UserId("owner"),
                Instant.now()
        ));
    }
}