package com.orchestrator.platform.executionengine.event;

import java.time.Instant;

public record ExecutionRetried(String executionId, String nodeId, int attempt, Instant occurredAt) implements ExecutionEngineEvent {
}