package com.orchestrator.platform.knowledgememoryruntime.memory;

public interface MemoryProvider {
    MemoryResponse retrieve(MemoryRequest request);

    void update(MemoryUpdateRequest request);
}