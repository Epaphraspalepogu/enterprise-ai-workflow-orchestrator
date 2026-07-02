package com.orchestrator.platform.registry.observability;

import com.orchestrator.platform.registry.domain.RegistryReference;

public interface AssetPopularityTelemetry {
    void recordUsage(RegistryReference reference);
}