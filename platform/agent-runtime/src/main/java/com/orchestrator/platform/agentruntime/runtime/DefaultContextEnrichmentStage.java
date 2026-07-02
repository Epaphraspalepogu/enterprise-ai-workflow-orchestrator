package com.orchestrator.platform.agentruntime.runtime;

import com.orchestrator.platform.agentruntime.application.pipeline.ContextEnrichmentStage;
import com.orchestrator.platform.agentruntime.domain.model.AgentContext;

public final class DefaultContextEnrichmentStage implements ContextEnrichmentStage {
    @Override
    public AgentContext enrich(AgentContext context) {
        return context;
    }
}