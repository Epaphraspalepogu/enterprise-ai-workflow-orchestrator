package com.orchestrator.platform.toolruntime.observability;

import java.time.Duration;

public interface LatencyTelemetry {
    void recordLatency(String stage, Duration latency);
}