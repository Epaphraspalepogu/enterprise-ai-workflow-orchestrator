package com.orchestrator.platform.distributedexecution.worker;

import java.time.Instant;

public record WorkerHeartbeat(String workerId, Instant at, WorkerHealth health, WorkerStatistics statistics) {
}