package com.orchestrator.platform.distributedexecution.coordinator;

import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;

import java.util.Set;

public record ExecutionPlanItem(NodeId nodeId, NodeType nodeType, int priority, Set<String> requiredCapabilities) {
    public ExecutionPlanItem {
        requiredCapabilities = requiredCapabilities == null ? Set.of() : Set.copyOf(requiredCapabilities);
    }
}