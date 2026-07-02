package com.orchestrator.platform.agentruntime.tool;

import java.util.Set;

public record ToolPolicy(Set<String> allowedTools, boolean requiresApproval) {
}