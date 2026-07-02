package com.orchestrator.platform.agentruntime.observability;

import java.util.Map;

public interface RuntimeTelemetry {
    void recordExecutionMetric(String name, double value, Map<String, String> tags);
}