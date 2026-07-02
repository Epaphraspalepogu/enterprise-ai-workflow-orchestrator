package com.orchestrator.platform.executionengine.timeout;

import java.time.Instant;

public record ExecutionTimeoutContext(Instant workflowStartedAt, Instant nodeStartedAt, Instant now) {
}