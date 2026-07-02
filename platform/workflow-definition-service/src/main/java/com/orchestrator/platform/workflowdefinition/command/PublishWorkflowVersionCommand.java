package com.orchestrator.platform.workflowdefinition.command;

import com.orchestrator.platform.coredomain.valueobject.Version;

public record PublishWorkflowVersionCommand(String workflowId, Version version) {
}