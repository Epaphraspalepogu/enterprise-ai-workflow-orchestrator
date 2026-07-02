package com.orchestrator.platform.executionengine.retry;

import java.time.Duration;
import java.time.Instant;

public record RetryHistoryEntry(int attempt, Duration delay, Instant at, String reason) {
}