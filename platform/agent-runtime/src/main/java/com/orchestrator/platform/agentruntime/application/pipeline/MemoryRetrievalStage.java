package com.orchestrator.platform.agentruntime.application.pipeline;

import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.agentruntime.memory.MemoryResult;

public interface MemoryRetrievalStage {
    MemoryResult retrieve(AgentContext context);
}