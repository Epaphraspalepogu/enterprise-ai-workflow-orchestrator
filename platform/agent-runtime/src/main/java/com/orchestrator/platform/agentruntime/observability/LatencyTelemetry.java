package com.orchestrator.platform.agentruntime.observability;

import java.time.Duration;

public interface LatencyTelemetry {
    void recordLatency(String operation, Duration duration);
}