package com.orchestrator.platform.promptruntime.observability;

import java.time.Duration;

public interface RenderLatencyTelemetry {
    void record(Duration latency);
}