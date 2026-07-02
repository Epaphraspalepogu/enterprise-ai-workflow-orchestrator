package com.orchestrator.platform.distributedexecution.integration.registry;

import com.orchestrator.platform.distributedexecution.coordinator.ExecutionPlanItem;
import com.orchestrator.platform.distributedexecution.coordinator.ExecutionRoute;
import com.orchestrator.platform.distributedexecution.coordinator.ExecutionRouter;

import java.util.Set;

public final class RegistryAwareExecutionRouter implements ExecutionRouter {

    private final DistributedExecutionRegistryResolver registryResolver;

    public RegistryAwareExecutionRouter(DistributedExecutionRegistryResolver registryResolver) {
        this.registryResolver = registryResolver;
    }

    @Override
    public ExecutionRoute route(ExecutionPlanItem item) {
        String capability = item.requiredCapabilities().stream().findFirst().orElse(item.nodeType().name().toLowerCase());
        String workerId = registryResolver.discoverWorkers(capability, 1).stream()
                .findFirst()
                .map(reference -> reference.assetId())
                .orElse("unassigned");
        return new ExecutionRoute(workerId, "partition-registry", Set.of("registry", capability));
    }
}