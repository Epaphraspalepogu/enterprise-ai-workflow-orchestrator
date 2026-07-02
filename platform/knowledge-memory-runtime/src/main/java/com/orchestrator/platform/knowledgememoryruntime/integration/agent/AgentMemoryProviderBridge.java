package com.orchestrator.platform.knowledgememoryruntime.integration.agent;

import com.orchestrator.platform.agentruntime.memory.MemoryProvider;
import com.orchestrator.platform.agentruntime.memory.MemoryQuery;
import com.orchestrator.platform.agentruntime.memory.MemoryResult;
import com.orchestrator.platform.agentruntime.memory.MemoryType;
import com.orchestrator.platform.agentruntime.memory.MemoryUpdate;

public final class AgentMemoryProviderBridge implements MemoryProvider {

    private final com.orchestrator.platform.knowledgememoryruntime.memory.MemoryProvider memoryProvider;

    public AgentMemoryProviderBridge(com.orchestrator.platform.knowledgememoryruntime.memory.MemoryProvider memoryProvider) {
        this.memoryProvider = memoryProvider;
    }

    @Override
    public MemoryResult retrieve(MemoryQuery query) {
        var response = memoryProvider.retrieve(new com.orchestrator.platform.knowledgememoryruntime.memory.MemoryRequest(
                query.executionId(), map(query.type()), query.queryText(), query.filters()));
        return new MemoryResult(response.entries().stream().map(entry -> entry.content()).toList());
    }

    @Override
    public void update(MemoryUpdate update) {
        memoryProvider.update(new com.orchestrator.platform.knowledgememoryruntime.memory.MemoryUpdateRequest(
                update.executionId(), map(update.type()),
                new com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryEntry(
                        java.util.UUID.randomUUID().toString(),
                        map(update.type()),
                        update.payload(),
                        java.util.Set.of(),
                        java.time.Instant.now(),
                        java.time.Instant.now(),
                        com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryStatus.ACTIVE)));
    }

    private com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryKind map(MemoryType type) {
        return switch (type) {
            case CONVERSATION -> com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryKind.CONVERSATION;
            case WORKFLOW -> com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryKind.WORKFLOW;
            case SEMANTIC -> com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryKind.SEMANTIC;
            case WORKING -> com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryKind.WORKING;
            case LONG_TERM -> com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryKind.LONG_TERM;
            case CHECKPOINT -> com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryKind.SESSION;
        };
    }
}