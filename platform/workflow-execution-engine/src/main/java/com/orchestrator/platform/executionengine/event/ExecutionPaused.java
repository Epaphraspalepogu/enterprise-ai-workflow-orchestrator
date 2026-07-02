package com.orchestrator.platform.executionengine.event;

import java.time.Instant;

public record ExecutionPaused(String executionId, Instant occurredAt) implements ExecutionEngineEvent {
}