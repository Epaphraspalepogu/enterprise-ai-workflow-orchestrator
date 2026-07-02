package com.orchestrator.platform.distributedexecution.worker;

import java.time.Instant;

public record WorkerFailure(String workerId, String reason, boolean recoverable, Instant occurredAt) {
}