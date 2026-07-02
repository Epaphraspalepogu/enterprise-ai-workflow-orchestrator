package com.orchestrator.platform.registry.observability;

import com.orchestrator.platform.coredomain.valueobject.Version;

public interface VersionAdoptionTelemetry {
    void recordAdoption(String assetId, Version version, long activeUsages);
}