package com.orchestrator.platform.toolruntime.execution;

import java.time.Instant;

public record ToolRuntimeEvent(String executionId, String nodeId, String eventName, Instant occurredAt) {
}