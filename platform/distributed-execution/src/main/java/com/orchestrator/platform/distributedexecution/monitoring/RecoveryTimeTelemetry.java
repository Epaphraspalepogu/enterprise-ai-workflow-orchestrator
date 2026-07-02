package com.orchestrator.platform.distributedexecution.monitoring;

import java.time.Duration;

public interface RecoveryTimeTelemetry {
    void recordRecovery(String executionId, Duration duration);
}