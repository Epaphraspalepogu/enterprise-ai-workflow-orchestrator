package com.orchestrator.platform.toolruntime.domain.model;

import java.time.Instant;

public record ToolSession(String sessionId, ToolState state, Instant createdAt, Instant updatedAt) {
}