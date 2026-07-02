package com.orchestrator.platform.workflowdefinition.command;

import java.util.Set;

public record AddTagsCommand(String workflowId, Set<String> tags) {
}