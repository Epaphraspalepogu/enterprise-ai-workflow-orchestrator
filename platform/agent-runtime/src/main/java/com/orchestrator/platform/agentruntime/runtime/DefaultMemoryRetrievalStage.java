package com.orchestrator.platform.agentruntime.runtime;

import com.orchestrator.platform.agentruntime.application.pipeline.MemoryRetrievalStage;
import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.agentruntime.memory.MemoryProvider;
import com.orchestrator.platform.agentruntime.memory.MemoryQuery;
import com.orchestrator.platform.agentruntime.memory.MemoryResult;
import com.orchestrator.platform.agentruntime.memory.MemoryType;

import java.util.Map;

public final class DefaultMemoryRetrievalStage implements MemoryRetrievalStage {

    private final MemoryProvider memoryProvider;

    public DefaultMemoryRetrievalStage(MemoryProvider memoryProvider) {
        this.memoryProvider = memoryProvider;
    }

    @Override
    public MemoryResult retrieve(AgentContext context) {
        return memoryProvider.retrieve(new MemoryQuery(context.executionId(), MemoryType.CONVERSATION, "recent-context", Map.of()));
    }
}