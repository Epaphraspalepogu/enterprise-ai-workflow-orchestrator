package com.orchestrator.platform.distributedexecution.coordinator;

import java.util.Set;

public record ExecutionRoute(String workerId, String partitionId, Set<String> labels) {
    public ExecutionRoute {
        labels = labels == null ? Set.of() : Set.copyOf(labels);
    }
}