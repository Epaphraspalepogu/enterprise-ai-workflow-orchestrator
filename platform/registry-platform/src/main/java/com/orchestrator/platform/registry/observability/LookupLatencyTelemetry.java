package com.orchestrator.platform.registry.observability;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.time.Duration;

public interface LookupLatencyTelemetry {
    void recordLookupLatency(RegistryReference reference, Duration latency, boolean cacheHit);
}