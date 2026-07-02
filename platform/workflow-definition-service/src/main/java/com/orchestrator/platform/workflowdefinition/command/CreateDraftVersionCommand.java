package com.orchestrator.platform.workflowdefinition.command;

import com.orchestrator.platform.coredomain.valueobject.Version;

public record CreateDraftVersionCommand(String workflowId, Version version) {
}