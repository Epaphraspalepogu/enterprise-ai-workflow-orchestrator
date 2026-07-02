package com.orchestrator.platform.distributedexecution;

import com.orchestrator.platform.distributedexecution.integration.registry.DistributedExecutionRegistryResolver;
import com.orchestrator.platform.distributedexecution.integration.registry.RegistryAwarePolicyProvider;
import com.orchestrator.platform.distributedexecution.integration.registry.RegistryAwareScheduleResolver;
import com.orchestrator.platform.registry.domain.RegistryCategory;
import com.orchestrator.platform.registry.domain.RegistryReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RegistryIntegrationTest {

    @Test
    void shouldResolveWorkersPoliciesSchedulesCapabilitiesViaRegistryContracts() {
        DistributedExecutionRegistryResolver resolver = new DistributedExecutionRegistryResolver() {
            @Override
            public List<RegistryReference> discoverWorkers(String capability, int limit) {
                return List.of(new RegistryReference("worker-1", RegistryCategory.PLUGIN, new Version(1, 0, 0), "org", "ws"));
            }

            @Override
            public List<RegistryReference> discoverExecutors(String nodeType, int limit) {
                return List.of(new RegistryReference("executor-1", RegistryCategory.PLUGIN, new Version(1, 0, 0), "org", "ws"));
            }

            @Override
            public List<RegistryReference> discoverPolicies(String policyScope, int limit) {
                return List.of(new RegistryReference("policy-1", RegistryCategory.POLICY, new Version(1, 0, 0), "org", "ws"));
            }

            @Override
            public List<RegistryReference> discoverSchedules(String workflowId, int limit) {
                return List.of(new RegistryReference("schedule-1", RegistryCategory.WORKFLOW, new Version(1, 0, 0), "org", "ws"));
            }

            @Override
            public List<RegistryReference> discoverCapabilities(String executionType, int limit) {
                return List.of(new RegistryReference("capability-1", RegistryCategory.MODEL, new Version(1, 0, 0), "org", "ws"));
            }
        };

        RegistryAwarePolicyProvider policyProvider = new RegistryAwarePolicyProvider(resolver);
        RegistryAwareScheduleResolver scheduleResolver = new RegistryAwareScheduleResolver(resolver);

        assertEquals(1, resolver.discoverWorkers("delay", 10).size());
        assertEquals(1, resolver.discoverExecutors("DELAY", 10).size());
        assertEquals(1, policyProvider.resolveRuntimePolicies().size());
        assertEquals(1, scheduleResolver.resolveSchedules("wf-1").size());
        assertEquals(1, resolver.discoverCapabilities("distributed", 10).size());
    }
}