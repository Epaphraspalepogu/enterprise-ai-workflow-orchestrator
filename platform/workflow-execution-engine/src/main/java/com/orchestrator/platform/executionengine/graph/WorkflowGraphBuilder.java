package com.orchestrator.platform.executionengine.graph;

import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.workflow.WorkflowEdge;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersion;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class WorkflowGraphBuilder {

    public WorkflowGraph build(WorkflowVersion workflowVersion) {
        Map<NodeId, WorkflowNode> nodes = workflowVersion.nodes().stream()
                .collect(Collectors.toUnmodifiableMap(WorkflowNode::nodeId, node -> node));
        Map<NodeId, List<WorkflowEdge>> adjacency = workflowVersion.edges().stream()
                .collect(Collectors.groupingBy(WorkflowEdge::from));
        return new WorkflowGraph(nodes, adjacency);
    }
}