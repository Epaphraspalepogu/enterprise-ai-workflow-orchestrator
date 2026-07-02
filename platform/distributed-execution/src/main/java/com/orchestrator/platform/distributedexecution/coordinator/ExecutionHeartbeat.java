package com.orchestrator.platform.distributedexecution.coordinator;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;

import java.time.Instant;
import java.util.Map;

public record ExecutionHeartbeat(ExecutionId executionId, String workerId, Instant at, Map<String, Object> metrics) {
    public ExecutionHeartbeat {
        metrics = metrics == null ? Map.of() : Map.copyOf(metrics);
    }
}