package com.orchestrator.platform.distributedexecution.state;

import java.time.Duration;
import java.time.Instant;

public record ExecutionLease(String leaseId, String ownerId, Instant acquiredAt, Duration ttl) {
}