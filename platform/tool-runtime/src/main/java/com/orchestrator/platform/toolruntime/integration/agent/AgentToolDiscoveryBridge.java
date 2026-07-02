package com.orchestrator.platform.toolruntime.integration.agent;

import com.orchestrator.platform.agentruntime.tool.ToolCapability;
import com.orchestrator.platform.agentruntime.tool.ToolContext;
import com.orchestrator.platform.agentruntime.tool.ToolPolicy;
import com.orchestrator.platform.agentruntime.tool.ToolResolver;
import com.orchestrator.platform.toolruntime.discovery.ToolDiscoveryRequest;
import com.orchestrator.platform.toolruntime.discovery.ToolDiscoveryService;

import java.util.List;
import java.util.Set;

public final class AgentToolDiscoveryBridge implements ToolResolver {

    private final ToolDiscoveryService discoveryService;

    public AgentToolDiscoveryBridge(ToolDiscoveryService discoveryService) {
        this.discoveryService = discoveryService;
    }

    @Override
    public List<ToolCapability> resolveCapabilities(ToolContext context, ToolPolicy policy) {
        return discoveryService.discover(new ToolDiscoveryRequest(Set.of(), Set.of(), null)).stream()
                .map(definition -> new ToolCapability(definition.metadata().toolId(), definition.metadata().name()))
                .toList();
    }
}