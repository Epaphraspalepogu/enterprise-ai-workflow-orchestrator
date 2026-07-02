package com.orchestrator.platform.workflowdefinition.command;

import com.orchestrator.platform.coredomain.valueobject.NodeId;

public record RemoveNodeCommand(String workflowId, NodeId nodeId) {
}