package com.orchestrator.platform.distributedexecution.state;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;

import java.time.Instant;
import java.util.Map;

public record ExecutionMetadata(ExecutionId executionId, String workflowId, String tenantId, String ownerId, Instant startedAt, Map<String, String> labels) {
    public ExecutionMetadata {
        labels = labels == null ? Map.of() : Map.copyOf(labels);
    }
}