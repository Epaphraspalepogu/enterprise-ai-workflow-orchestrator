package com.orchestrator.platform.workflowdefinition.command;

import com.orchestrator.platform.coredomain.valueobject.NodeId;

public record MoveNodeCommand(String workflowId, NodeId nodeId, int targetIndex) {
}