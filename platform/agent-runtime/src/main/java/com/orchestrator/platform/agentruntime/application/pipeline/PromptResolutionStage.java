package com.orchestrator.platform.agentruntime.application.pipeline;

import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.agentruntime.domain.model.AgentDefinition;

public interface PromptResolutionStage {
    String resolve(AgentDefinition definition, AgentContext context);
}