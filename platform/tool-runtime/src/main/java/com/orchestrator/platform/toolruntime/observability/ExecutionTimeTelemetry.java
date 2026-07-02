package com.orchestrator.platform.toolruntime.observability;

import java.time.Duration;

public interface ExecutionTimeTelemetry {
    void recordExecutionTime(String toolId, Duration duration);
}