package com.orchestrator.platform.toolruntime.domain.model;

import com.orchestrator.platform.coredomain.valueobject.ToolReference;

public record ToolDefinition(
        ToolReference reference,
        ToolMetadata metadata,
        ToolCapabilities capabilities,
        ToolConfiguration configuration,
        ToolSchema schema
) {
}