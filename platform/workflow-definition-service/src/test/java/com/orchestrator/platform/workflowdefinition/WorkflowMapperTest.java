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
import com.orchestrator.platform.workflowdefinition.mapper.WorkflowApplicationMapper;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WorkflowMapperTest {

    @Test
    void shouldMapWorkflowSummary() {
        WorkflowNode start = new WorkflowNode(new NodeId("start"), NodeType.START, "Start", new WorkflowNodeConfiguration.StartNodeConfiguration());
        WorkflowNode end = new WorkflowNode(new NodeId("end"), NodeType.END, "End", new WorkflowNodeConfiguration.EndNodeConfiguration());
        WorkflowAggregate aggregate = new WorkflowAggregate(
                new WorkflowId("wf_map"),
                new WorkspaceId("ws_map"),
                "Workflow",
                "Description",
                new WorkflowTrigger(TriggerType.MANUAL, new Expression("true")),
                List.of(start, end),
                List.of(new WorkflowEdge(start.nodeId(), end.nodeId(), new Expression("true"), "next", 0)),
                new UserId("owner"),
                new UserId("owner"),
                Instant.now()
        );
        var summary = WorkflowApplicationMapper.INSTANCE.toSummary(aggregate);
        assertEquals("wf_map", summary.workflowId());
    }
}