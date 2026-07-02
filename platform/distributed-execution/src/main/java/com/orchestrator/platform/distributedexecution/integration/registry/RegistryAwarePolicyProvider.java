package com.orchestrator.platform.distributedexecution.integration.registry;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public final class RegistryAwarePolicyProvider {

    private final DistributedExecutionRegistryResolver resolver;

    public RegistryAwarePolicyProvider(DistributedExecutionRegistryResolver resolver) {
        this.resolver = resolver;
    }

    public List<RegistryReference> resolveRuntimePolicies() {
        return resolver.discoverPolicies("RUNTIME", 50);
    }

    public List<RegistryReference> resolveSchedulingPolicies() {
        return resolver.discoverPolicies("SCHEDULING", 50);
    }
}