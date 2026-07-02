package com.orchestrator.platform.executionengine.event;

import java.time.Instant;

public record ExecutionTimedOut(String executionId, String reason, Instant occurredAt) implements ExecutionEngineEvent {
}