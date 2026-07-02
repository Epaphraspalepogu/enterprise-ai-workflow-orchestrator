package com.orchestrator.platform.executionengine.event;

import java.time.Instant;

public record ExecutionResumed(String executionId, Instant occurredAt) implements ExecutionEngineEvent {
}