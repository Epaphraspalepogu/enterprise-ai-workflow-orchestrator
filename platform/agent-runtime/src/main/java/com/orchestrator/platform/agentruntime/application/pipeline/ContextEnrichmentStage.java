package com.orchestrator.platform.agentruntime.application.pipeline;

import com.orchestrator.platform.agentruntime.domain.model.AgentContext;

public interface ContextEnrichmentStage {
    AgentContext enrich(AgentContext context);
}