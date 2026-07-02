package com.orchestrator.platform.executionengine.graph;

import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.workflow.WorkflowEdge;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

public final class WorkflowGraph {

    private final Map<NodeId, WorkflowNode> nodesById;
    private final Map<NodeId, List<WorkflowEdge>> outgoing;

    public WorkflowGraph(Map<NodeId, WorkflowNode> nodesById, Map<NodeId, List<WorkflowEdge>> outgoing) {
        this.nodesById = Map.copyOf(nodesById);
        this.outgoing = outgoing.entrySet().stream()
                .collect(java.util.stream.Collectors.toUnmodifiableMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().stream().sorted(Comparator.comparingInt(WorkflowEdge::priority)).toList()));
    }

    public WorkflowNode startNode() {
        return nodesById.values().stream()
                .filter(node -> node.type() == NodeType.START)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("start node not found"));
    }

    public WorkflowNode node(NodeId nodeId) {
        WorkflowNode node = nodesById.get(nodeId);
        if (node == null) {
            throw new IllegalStateException("node not found: " + nodeId.value());
        }
        return node;
    }

    public List<WorkflowEdge> outgoing(NodeId nodeId) {
        return outgoing.getOrDefault(nodeId, List.of());
    }
}