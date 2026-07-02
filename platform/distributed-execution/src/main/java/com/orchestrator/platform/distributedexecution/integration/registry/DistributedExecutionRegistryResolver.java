package com.orchestrator.platform.distributedexecution.integration.registry;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public interface DistributedExecutionRegistryResolver {
    List<RegistryReference> discoverWorkers(String capability, int limit);

    List<RegistryReference> discoverExecutors(String nodeType, int limit);

    List<RegistryReference> discoverPolicies(String policyScope, int limit);

    List<RegistryReference> discoverSchedules(String workflowId, int limit);

    List<RegistryReference> discoverCapabilities(String executionType, int limit);
}