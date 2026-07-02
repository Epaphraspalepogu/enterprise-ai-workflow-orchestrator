package com.orchestrator.platform.coredomain.valueobject;

public record ToolReference(ToolId toolId, Version version) {
    public ToolReference {
        if (toolId == null || version == null) {
            throw new IllegalArgumentException("toolId and version must not be null");
        }
    }
}