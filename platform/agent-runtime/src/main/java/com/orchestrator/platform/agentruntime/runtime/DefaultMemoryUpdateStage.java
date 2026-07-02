package com.orchestrator.platform.agentruntime.runtime;

import com.orchestrator.platform.agentruntime.application.pipeline.MemoryUpdateStage;
import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.agentruntime.domain.model.AgentOutput;
import com.orchestrator.platform.agentruntime.memory.MemoryProvider;
import com.orchestrator.platform.agentruntime.memory.MemoryType;
import com.orchestrator.platform.agentruntime.memory.MemoryUpdate;

public final class DefaultMemoryUpdateStage implements MemoryUpdateStage {

    private final MemoryProvider memoryProvider;

    public DefaultMemoryUpdateStage(MemoryProvider memoryProvider) {
        this.memoryProvider = memoryProvider;
    }

    @Override
    public void update(AgentContext context, AgentOutput output) {
        memoryProvider.update(new MemoryUpdate(context.executionId(), MemoryType.CONVERSATION, output.payload()));
    }
}