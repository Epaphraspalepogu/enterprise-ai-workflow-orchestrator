package com.orchestrator.platform.agentruntime.memory;

import java.util.Map;

public record MemoryUpdate(String executionId, MemoryType type, Map<String, Object> payload) {
    public MemoryUpdate {
        payload = payload == null ? Map.of() : Map.copyOf(payload);
    }
}