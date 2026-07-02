package com.orchestrator.platform.executionengine.retry;

import java.util.List;

public record RetryContext(int attempt, List<RetryHistoryEntry> history, Throwable lastError) {
}