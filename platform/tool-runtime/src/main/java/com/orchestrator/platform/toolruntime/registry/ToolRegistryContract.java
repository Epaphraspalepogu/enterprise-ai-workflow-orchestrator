package com.orchestrator.platform.toolruntime.registry;

import com.orchestrator.platform.coredomain.valueobject.ToolReference;
import com.orchestrator.platform.toolruntime.domain.model.ToolDefinition;

import java.util.List;

public interface ToolRegistryContract extends com.orchestrator.platform.registry.registry.tool.ToolRegistry<ToolDefinition> {
    ToolDefinition getTool(ToolReference reference);

    List<ToolDefinition> listTools(String tenantId);
}