package com.orchestrator.platform.agentruntime.execution;

import java.time.Instant;

public record AgentRuntimeEvent(String executionId, String nodeId, String name, Instant occurredAt) {
}