package com.orchestrator.platform.coredomain.workflow;

import com.orchestrator.platform.coredomain.valueobject.Expression;
import com.orchestrator.platform.coredomain.valueobject.NodeId;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record WorkflowEdge(NodeId from, NodeId to, Expression condition, String label, int priority) {
    public WorkflowEdge {
        if (from == null || to == null) {
            throw new IllegalArgumentException("from and to must not be null");
        }
        requireNonBlank(label, "edgeLabel");
        if (priority < 0) {
            throw new IllegalArgumentException("priority must be non-negative");
        }
    }
}