package com.orchestrator.platform.executionengine.event;

import java.time.Instant;

public record CheckpointCreated(String executionId, String checkpointId, Instant occurredAt) implements ExecutionEngineEvent {
}