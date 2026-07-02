package com.orchestrator.platform.workflowdefinition.dto;

import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;

public record NodeDetailsDto(NodeId nodeId, NodeType nodeType, String label, String configurationType) {
}