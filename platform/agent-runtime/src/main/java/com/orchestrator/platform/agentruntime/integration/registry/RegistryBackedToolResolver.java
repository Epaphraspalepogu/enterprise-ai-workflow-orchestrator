package com.orchestrator.platform.agentruntime.integration.registry;

import com.orchestrator.platform.agentruntime.tool.ToolCapability;
import com.orchestrator.platform.agentruntime.tool.ToolContext;
import com.orchestrator.platform.agentruntime.tool.ToolPolicy;
import com.orchestrator.platform.agentruntime.tool.ToolResolver;
import com.orchestrator.platform.registry.registry.tool.ToolRegistry;

import java.util.List;

public final class RegistryBackedToolResolver implements ToolResolver {

    private final ToolRegistry<ToolCapability> toolRegistry;

    public RegistryBackedToolResolver(ToolRegistry<ToolCapability> toolRegistry) {
        this.toolRegistry = toolRegistry;
    }

    @Override
    public List<ToolCapability> resolveCapabilities(ToolContext context, ToolPolicy policy) {
        List<ToolCapability> discovered = toolRegistry.discoverByCapability("generic", 200)
                .stream()
                .map(entry -> entry.asset())
                .toList();
        if (policy.allowedTools() == null || policy.allowedTools().isEmpty()) {
            return discovered;
        }
        return discovered.stream()
                .filter(capability -> policy.allowedTools().contains(capability.name()))
                .toList();
    }
}