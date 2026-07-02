package com.orchestrator.platform.distributedexecution.coordinator;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;

import java.time.Duration;
import java.time.Instant;

public record ExecutionLease(ExecutionId executionId, String leaseId, String ownerId, Instant acquiredAt, Duration ttl) {
}