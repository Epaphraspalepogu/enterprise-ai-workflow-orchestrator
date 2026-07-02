package com.orchestrator.platform.agentruntime.execution;

import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.executionengine.context.ExecutionContext;

import java.time.Instant;

public final class ExecutionContextMapper {

    public AgentContext toAgentContext(ExecutionContext executionContext) {
        return new AgentContext(
                executionContext.metadata().executionId().value(),
                executionContext.metadata().workflowId().value(),
                executionContext.metadata().workflowVersion().toString(),
                executionContext.metadata().tenantId(),
                executionContext.metadata().userId(),
                executionContext.metadata().traceId(),
                executionContext.metadata().correlationId(),
                executionContext.variables(),
                Instant.now()
        );
    }
}