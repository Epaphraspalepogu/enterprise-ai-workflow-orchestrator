package com.orchestrator.platform.agentruntime.memory;

import java.util.List;
import java.util.Map;

public record MemoryResult(List<Map<String, Object>> records) {
    public MemoryResult {
        records = records == null ? List.of() : List.copyOf(records);
    }
}