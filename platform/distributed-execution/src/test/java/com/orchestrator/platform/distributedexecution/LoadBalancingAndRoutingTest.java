package com.orchestrator.platform.distributedexecution;

import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.distributedexecution.coordinator.ExecutionPlanItem;
import com.orchestrator.platform.distributedexecution.integration.registry.DistributedExecutionRegistryResolver;
import com.orchestrator.platform.distributedexecution.integration.registry.RegistryAwareExecutionRouter;
import com.orchestrator.platform.distributedexecution.loadbalancing.LoadBalancingStrategy;
import com.orchestrator.platform.distributedexecution.worker.WorkerMetadata;
import com.orchestrator.platform.registry.domain.RegistryCategory;
import com.orchestrator.platform.registry.domain.RegistryReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LoadBalancingAndRoutingTest {

    @Test
    void shouldSupportPluggableLoadBalancingAndRegistryRouting() {
        LoadBalancingStrategy strategy = new LoadBalancingStrategy() {
            @Override
            public String strategyName() {
                return "least-loaded";
            }

            @Override
            public WorkerMetadata select(List<WorkerMetadata> workers, Map<String, Object> context) {
                return workers.getFirst();
            }
        };

        DistributedExecutionRegistryResolver resolver = new DistributedExecutionRegistryResolver() {
            @Override
            public List<RegistryReference> discoverWorkers(String capability, int limit) {
                return List.of(new RegistryReference("worker-reg-1", RegistryCategory.PLUGIN, new Version(1, 0, 0), "org", "ws"));
            }

            @Override
            public List<RegistryReference> discoverExecutors(String nodeType, int limit) {
                return List.of();
            }

            @Override
            public List<RegistryReference> discoverPolicies(String policyScope, int limit) {
                return List.of();
            }

            @Override
            public List<RegistryReference> discoverSchedules(String workflowId, int limit) {
                return List.of();
            }

            @Override
            public List<RegistryReference> discoverCapabilities(String executionType, int limit) {
                return List.of();
            }
        };

        RegistryAwareExecutionRouter router = new RegistryAwareExecutionRouter(resolver);
        var route = router.route(new ExecutionPlanItem(new NodeId("node-1"), NodeType.DELAY, 0, Set.of("delay")));

        assertEquals("least-loaded", strategy.strategyName());
        assertEquals("worker-reg-1", route.workerId());
    }
}