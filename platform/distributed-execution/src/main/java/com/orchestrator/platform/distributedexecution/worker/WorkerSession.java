package com.orchestrator.platform.distributedexecution.worker;

import java.time.Instant;

public record WorkerSession(String sessionId, String workerId, Instant startedAt, WorkerLifecycle lifecycle) {
}