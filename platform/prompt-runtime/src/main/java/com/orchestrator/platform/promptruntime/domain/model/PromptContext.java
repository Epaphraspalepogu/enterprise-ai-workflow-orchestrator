package com.orchestrator.platform.promptruntime.domain.model;

import java.util.Map;

public record PromptContext(
        Map<String, Object> organizationContext,
        Map<String, Object> workspaceContext,
        Map<String, Object> workflowContext,
        Map<String, Object> agentContext,
        Map<String, Object> runtimeContext
) {
    public PromptContext {
        organizationContext = organizationContext == null ? Map.of() : Map.copyOf(organizationContext);
        workspaceContext = workspaceContext == null ? Map.of() : Map.copyOf(workspaceContext);
        workflowContext = workflowContext == null ? Map.of() : Map.copyOf(workflowContext);
        agentContext = agentContext == null ? Map.of() : Map.copyOf(agentContext);
        runtimeContext = runtimeContext == null ? Map.of() : Map.copyOf(runtimeContext);
    }
}