package com.orchestrator.platform.registry.observability;

import com.orchestrator.platform.registry.domain.RegistryCategory;

public interface RegistryUsageTelemetry {
    void recordRegistryLookup(RegistryCategory category, String outcome);
}