package com.orchestrator.platform.agentruntime.memory;

public interface MemoryProvider {
    MemoryResult retrieve(MemoryQuery query);

    void update(MemoryUpdate update);
}