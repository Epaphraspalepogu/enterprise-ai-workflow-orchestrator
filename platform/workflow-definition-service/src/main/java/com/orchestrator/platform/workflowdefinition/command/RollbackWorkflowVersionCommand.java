package com.orchestrator.platform.workflowdefinition.command;

import com.orchestrator.platform.coredomain.valueobject.Version;

public record RollbackWorkflowVersionCommand(String workflowId, Version version) {
}