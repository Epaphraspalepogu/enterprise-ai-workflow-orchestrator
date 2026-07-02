package com.orchestrator.platform.registry.observability;

import com.orchestrator.platform.registry.domain.RegistryCategory;

import java.time.Duration;
import java.util.List;

public interface SearchLatencyTelemetry {
    void recordSearchLatency(String searchType, List<RegistryCategory> categories, Duration latency);
}