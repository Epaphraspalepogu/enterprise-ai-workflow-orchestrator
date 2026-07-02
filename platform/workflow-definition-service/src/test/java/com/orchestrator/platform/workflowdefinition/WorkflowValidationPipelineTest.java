package com.orchestrator.platform.workflowdefinition;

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
import com.orchestrator.platform.workflowdefinition.validator.WorkflowValidationPipeline;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;

class WorkflowValidationPipelineTest {

    @Test
    void shouldReportDisconnectedNodeIssue() {
        WorkflowNode start = new WorkflowNode(new NodeId("start"), NodeType.START, "Start", new WorkflowNodeConfiguration.StartNodeConfiguration());
        WorkflowNode end = new WorkflowNode(new NodeId("end"), NodeType.END, "End", new WorkflowNodeConfiguration.EndNodeConfiguration());
        WorkflowNode orphan = new WorkflowNode(new NodeId("orphan"), NodeType.TOOL, "Orphan",
                new WorkflowNodeConfiguration.ToolNodeConfiguration(null, null,
                        new com.orchestrator.platform.coredomain.valueobject.RetryPolicy(1, java.time.Duration.ZERO,
                                com.orchestrator.platform.coredomain.valueobject.RetryPolicy.BackoffMode.FIXED),
                        new com.orchestrator.platform.coredomain.valueobject.Timeout(java.time.Duration.ofSeconds(1))));

        WorkflowAggregate aggregate = new WorkflowAggregate(
                new WorkflowId("wf_disconnected"),
                new WorkspaceId("ws_1"),
                "Workflow",
                "Description",
                new WorkflowTrigger(TriggerType.MANUAL, new Expression("true")),
                List.of(start, end, orphan),
                List.of(new WorkflowEdge(start.nodeId(), end.nodeId(), new Expression("true"), "next", 0)),
                new UserId("owner"),
                new UserId("owner"),
                Instant.now()
        );

        var report = new WorkflowValidationPipeline().validate(aggregate);
        assertFalse(report.valid());
    }
}