package com.orchestrator.platform.distributedexecution.checkpoint;

import java.util.Map;

public record StateSnapshot(Map<String, Object> values) {
    public StateSnapshot {
        values = values == null ? Map.of() : Map.copyOf(values);
    }
}