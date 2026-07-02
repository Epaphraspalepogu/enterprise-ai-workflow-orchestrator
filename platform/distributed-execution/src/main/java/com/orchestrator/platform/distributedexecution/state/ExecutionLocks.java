package com.orchestrator.platform.distributedexecution.state;

import java.time.Instant;

public record ExecutionLocks(String executionLockId, String ownerId, Instant acquiredAt) {
}