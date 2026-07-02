package com.orchestrator.platform.executionengine.event;

import java.time.Instant;

public record NodeStarted(String executionId, String nodeId, Instant occurredAt) implements ExecutionEngineEvent {
}