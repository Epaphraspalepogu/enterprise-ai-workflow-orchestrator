package com.orchestrator.platform.coredomain;

import com.orchestrator.platform.coredomain.valueobject.Expression;
import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.valueobject.TriggerType;
import com.orchestrator.platform.coredomain.valueobject.UserId;
import com.orchestrator.platform.coredomain.valueobject.WorkflowId;
import com.orchestrator.platform.coredomain.valueobject.WorkspaceId;
import com.orchestrator.platform.coredomain.workflow.WorkflowAggregate;
import com.orchestrator.platform.coredomain.workflow.WorkflowEdge;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowNodeConfiguration;
import com.orchestrator.platform.coredomain.workflow.WorkflowTrigger;

import java.time.Instant;
import java.util.List;

final class DomainFixtures {

    private DomainFixtures() {
    }

    static WorkflowAggregate minimalWorkflow() {
        WorkflowNode start = new WorkflowNode(new NodeId("n_start"), NodeType.START, "Start",
                new WorkflowNodeConfiguration.StartNodeConfiguration());
        WorkflowNode end = new WorkflowNode(new NodeId("n_end"), NodeType.END, "End",
                new WorkflowNodeConfiguration.EndNodeConfiguration());

        WorkflowEdge edge = new WorkflowEdge(start.nodeId(), end.nodeId(), new Expression("true"), "next", 0);

        return new WorkflowAggregate(
                new WorkflowId("wf_1"),
                new WorkspaceId("ws_1"),
                "Sample Workflow",
                "A sample workflow",
                new WorkflowTrigger(TriggerType.MANUAL, new Expression("true")),
                List.of(start, end),
                List.of(edge),
                new UserId("user_1"),
                new UserId("user_1"),
                Instant.parse("2026-01-01T00:00:00Z")
        );
    }
}