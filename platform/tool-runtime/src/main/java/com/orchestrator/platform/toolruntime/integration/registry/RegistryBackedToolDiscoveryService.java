package com.orchestrator.platform.toolruntime.integration.registry;

import com.orchestrator.platform.registry.domain.RegistryCategory;
import com.orchestrator.platform.registry.domain.RegistryFilter;
import com.orchestrator.platform.registry.domain.RegistrySearchRequest;
import com.orchestrator.platform.registry.domain.RegistrySearchResult;
import com.orchestrator.platform.registry.registry.tool.ToolRegistry;
import com.orchestrator.platform.toolruntime.discovery.ToolDiscoveryRequest;
import com.orchestrator.platform.toolruntime.discovery.ToolDiscoveryService;
import com.orchestrator.platform.toolruntime.domain.model.ToolDefinition;

import java.util.Set;

public final class RegistryBackedToolDiscoveryService implements ToolDiscoveryService {

    private final ToolRegistry<ToolDefinition> toolRegistry;

    public RegistryBackedToolDiscoveryService(ToolRegistry<ToolDefinition> toolRegistry) {
        this.toolRegistry = toolRegistry;
    }

    @Override
    public java.util.List<ToolDefinition> discover(ToolDiscoveryRequest request) {
        RegistrySearchResult<ToolDefinition> result = toolRegistry.search(new RegistrySearchRequest(
                null,
                new RegistryFilter(Set.of(), Set.of(RegistryCategory.TOOL), request.tags(), null, java.util.Map.of()),
                null,
                0,
                200
        ));
        return result.entries().stream()
                .map(entry -> entry.asset())
                .filter(definition -> request.providerType() == null || request.providerType().equals(definition.configuration().providerType()))
                .toList();
    }
}