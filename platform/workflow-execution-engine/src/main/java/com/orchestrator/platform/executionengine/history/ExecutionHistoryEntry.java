package com.orchestrator.platform.executionengine.history;

import java.time.Instant;

public record ExecutionHistoryEntry(String eventType, String message, Instant at) {
}