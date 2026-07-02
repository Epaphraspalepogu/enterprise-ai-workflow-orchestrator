package com.orchestrator.platform.distributedexecution.worker;

import java.util.Map;
import java.util.Set;

public record WorkerMetadata(String workerId, String host, Set<WorkerCapability> capabilities, Map<String, String> labels) {
    public WorkerMetadata {
        capabilities = capabilities == null ? Set.of() : Set.copyOf(capabilities);
        labels = labels == null ? Map.of() : Map.copyOf(labels);
    }
}