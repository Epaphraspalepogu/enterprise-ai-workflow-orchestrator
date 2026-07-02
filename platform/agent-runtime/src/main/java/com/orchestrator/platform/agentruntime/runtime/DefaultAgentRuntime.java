package com.orchestrator.platform.agentruntime.runtime;

import com.orchestrator.platform.agentruntime.application.pipeline.AgentExecutionPipeline;
import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.agentruntime.domain.model.AgentDefinition;
import com.orchestrator.platform.agentruntime.domain.model.AgentExecutionResult;
import com.orchestrator.platform.agentruntime.domain.model.AgentInput;

public final class DefaultAgentRuntime implements AgentRuntime {

    private final AgentExecutionPipeline pipeline;

    public DefaultAgentRuntime(AgentExecutionPipeline pipeline) {
        this.pipeline = pipeline;
    }

    @Override
    public AgentExecutionResult execute(AgentDefinition definition, AgentContext context, AgentInput input) {
        return pipeline.execute(definition, context, input);
    }
}