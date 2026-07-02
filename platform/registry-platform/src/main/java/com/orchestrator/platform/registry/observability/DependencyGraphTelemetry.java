package com.orchestrator.platform.registry.observability;

import com.orchestrator.platform.registry.domain.RegistryReference;

public interface DependencyGraphTelemetry {
    void recordDependencyDepth(RegistryReference reference, int depth);
}