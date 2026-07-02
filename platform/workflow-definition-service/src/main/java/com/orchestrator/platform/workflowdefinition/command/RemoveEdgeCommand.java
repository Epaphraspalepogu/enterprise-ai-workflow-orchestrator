package com.orchestrator.platform.workflowdefinition.command;

import com.orchestrator.platform.coredomain.valueobject.NodeId;

public record RemoveEdgeCommand(String workflowId, NodeId from, NodeId to) {
}