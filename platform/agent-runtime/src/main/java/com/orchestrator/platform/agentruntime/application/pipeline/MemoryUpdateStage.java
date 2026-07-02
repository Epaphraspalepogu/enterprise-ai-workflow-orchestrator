package com.orchestrator.platform.agentruntime.application.pipeline;

import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.agentruntime.domain.model.AgentOutput;

public interface MemoryUpdateStage {
    void update(AgentContext context, AgentOutput output);
}