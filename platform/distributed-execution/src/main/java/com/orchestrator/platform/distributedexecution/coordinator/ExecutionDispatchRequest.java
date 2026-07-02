package com.orchestrator.platform.distributedexecution.coordinator;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.NodeId;

import java.util.Map;

public record ExecutionDispatchRequest(ExecutionId executionId, NodeId nodeId, String workerId, Map<String, Object> payload) {
    public ExecutionDispatchRequest {
        payload = payload == null ? Map.of() : Map.copyOf(payload);
    }
}