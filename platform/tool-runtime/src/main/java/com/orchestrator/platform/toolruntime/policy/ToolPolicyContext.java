package com.orchestrator.platform.toolruntime.policy;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;

public record ToolPolicyContext(ToolRequest request) {
}