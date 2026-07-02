package com.orchestrator.platform.workflowdefinition.command;

import com.orchestrator.platform.coredomain.valueobject.Version;

public record CloneWorkflowVersionCommand(String workflowId, Version sourceVersion, Version targetVersion) {
}