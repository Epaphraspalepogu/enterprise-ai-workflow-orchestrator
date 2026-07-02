package com.orchestrator.platform.distributedexecution.worker;

import java.time.Instant;

public record WorkerRegistration(String workerId, WorkerMetadata metadata, Instant registeredAt) {
}