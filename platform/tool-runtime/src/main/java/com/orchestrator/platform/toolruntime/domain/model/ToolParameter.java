package com.orchestrator.platform.toolruntime.domain.model;

public record ToolParameter(String name, Object value, boolean required) {
}