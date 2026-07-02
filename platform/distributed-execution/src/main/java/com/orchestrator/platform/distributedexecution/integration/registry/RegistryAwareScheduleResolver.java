package com.orchestrator.platform.distributedexecution.integration.registry;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public final class RegistryAwareScheduleResolver {

    private final DistributedExecutionRegistryResolver resolver;

    public RegistryAwareScheduleResolver(DistributedExecutionRegistryResolver resolver) {
        this.resolver = resolver;
    }

    public List<RegistryReference> resolveSchedules(String workflowId) {
        return resolver.discoverSchedules(workflowId, 100);
    }
}