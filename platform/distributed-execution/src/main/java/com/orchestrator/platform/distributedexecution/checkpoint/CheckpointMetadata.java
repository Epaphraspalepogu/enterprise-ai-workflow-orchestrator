package com.orchestrator.platform.distributedexecution.checkpoint;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;

import java.time.Instant;
import java.util.Map;

public record CheckpointMetadata(String checkpointId, ExecutionId executionId, String nodeId, Instant createdAt, Map<String, String> labels) {
    public CheckpointMetadata {
        labels = labels == null ? Map.of() : Map.copyOf(labels);
    }
}