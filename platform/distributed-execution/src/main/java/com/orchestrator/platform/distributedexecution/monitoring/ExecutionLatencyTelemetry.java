package com.orchestrator.platform.distributedexecution.monitoring;

import java.time.Duration;

public interface ExecutionLatencyTelemetry {
    void recordLatency(String executionId, Duration latency);
}