package com.orchestrator.platform.toolruntime.discovery;

import com.orchestrator.platform.toolruntime.domain.model.ToolDefinition;

import java.util.List;

public interface ToolDiscoveryService {
    List<ToolDefinition> discover(ToolDiscoveryRequest request);
}