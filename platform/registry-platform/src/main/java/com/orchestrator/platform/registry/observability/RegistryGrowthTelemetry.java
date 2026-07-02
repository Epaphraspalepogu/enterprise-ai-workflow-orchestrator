package com.orchestrator.platform.registry.observability;

import com.orchestrator.platform.registry.domain.RegistryCategory;

public interface RegistryGrowthTelemetry {
    void recordAssetCount(RegistryCategory category, long totalAssets);
}