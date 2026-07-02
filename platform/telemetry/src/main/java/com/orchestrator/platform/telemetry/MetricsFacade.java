package com.orchestrator.platform.telemetry;

import java.util.Map;

public interface MetricsFacade {
    void incrementCounter(String name, Map<String, String> tags);

    void recordGauge(String name, double value, Map<String, String> tags);

    void recordHistogram(String name, double value, Map<String, String> tags);
}