package com.orchestrator.platform.executionengine.event;

import java.time.Instant;

public record NodeFailed(String executionId, String nodeId, String reason, Instant occurredAt) implements ExecutionEngineEvent {
}