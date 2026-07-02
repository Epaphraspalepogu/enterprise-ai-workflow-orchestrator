package com.orchestrator.platform.distributedexecution.coordinator;

import java.time.Duration;

public record CoordinatorPolicy(Duration leaseTtl, int maxAssignmentsPerWorker, int maxPlanPartitions) {
}