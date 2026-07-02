package com.orchestrator.platform.distributedexecution.monitoring;

import java.time.Duration;

public interface SchedulingDelayTelemetry {
    void recordDelay(String scheduleId, Duration delay);
}