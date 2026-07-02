package com.orchestrator.platform.workflowdefinition.command;

import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.workflow.WorkflowNodeConfiguration;

public record ConfigureNodeCommand(String workflowId, NodeId nodeId, WorkflowNodeConfiguration configuration) {
}