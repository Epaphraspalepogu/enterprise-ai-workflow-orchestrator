package com.orchestrator.platform.executionengine.event;

import java.time.Instant;

public record ExecutionCancelled(String executionId, Instant occurredAt) implements ExecutionEngineEvent {
}