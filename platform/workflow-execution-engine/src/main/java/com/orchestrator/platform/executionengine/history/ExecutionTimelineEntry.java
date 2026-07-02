package com.orchestrator.platform.executionengine.history;

import java.time.Instant;

public record ExecutionTimelineEntry(String phase, Instant startedAt, Instant endedAt) {
}