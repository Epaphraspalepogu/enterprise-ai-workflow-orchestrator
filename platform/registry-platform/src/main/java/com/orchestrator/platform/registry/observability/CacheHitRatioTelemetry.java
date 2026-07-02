package com.orchestrator.platform.registry.observability;

import com.orchestrator.platform.registry.domain.RegistryCategory;

public interface CacheHitRatioTelemetry {
    void recordCacheHitRatio(RegistryCategory category, double hitRatio);
}