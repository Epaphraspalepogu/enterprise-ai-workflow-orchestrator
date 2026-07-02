package com.orchestrator.platform.toolruntime.domain.model;

public record ToolLifecycleTransition(ToolState from, ToolState to) {
}