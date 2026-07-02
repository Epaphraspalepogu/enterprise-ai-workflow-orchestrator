package com.orchestrator.platform.distributedexecution.scheduler;

import java.time.Instant;
import java.util.List;

public interface Scheduler {
    void register(ScheduleDefinition definition);

    void cancel(String scheduleId);

    List<ScheduledExecution> dueExecutions(Instant at);
}