package com.orchestrator.platform.workflowdefinition.command;

import java.util.Set;

public record RemoveTagsCommand(String workflowId, Set<String> tags) {
}