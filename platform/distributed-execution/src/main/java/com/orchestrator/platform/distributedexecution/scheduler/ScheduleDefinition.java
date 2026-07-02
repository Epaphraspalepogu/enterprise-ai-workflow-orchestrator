package com.orchestrator.platform.distributedexecution.scheduler;

import java.time.Instant;
import java.util.Map;

public record ScheduleDefinition(String scheduleId,
                                 String workflowId,
                                 ScheduleType type,
                                 String expression,
                                 Instant startAt,
                                 Instant endAt,
                                 SchedulePriority priority,
                                 Map<String, String> metadata) {
    public ScheduleDefinition {
        metadata = metadata == null ? Map.of() : Map.copyOf(metadata);
    }
}