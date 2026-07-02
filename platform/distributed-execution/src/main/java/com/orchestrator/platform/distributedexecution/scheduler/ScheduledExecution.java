package com.orchestrator.platform.distributedexecution.scheduler;

import java.time.Instant;

public record ScheduledExecution(String scheduleId, String executionId, Instant plannedAt, SchedulePriority priority) {
}