package com.orchestrator.platform.coredomain.workflow;

import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record WorkflowNode(NodeId nodeId, NodeType type, String label, WorkflowNodeConfiguration configuration) {
    public WorkflowNode {
        if (nodeId == null || type == null || configuration == null) {
            throw new IllegalArgumentException("nodeId, type and configuration must not be null");
        }
        requireNonBlank(label, "nodeLabel");
    }
}