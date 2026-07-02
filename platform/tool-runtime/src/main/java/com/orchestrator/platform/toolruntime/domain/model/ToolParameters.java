package com.orchestrator.platform.toolruntime.domain.model;

import java.util.Map;

public record ToolParameters(Map<String, ToolParameter> values) {
    public ToolParameters {
        values = values == null ? Map.of() : Map.copyOf(values);
    }
}