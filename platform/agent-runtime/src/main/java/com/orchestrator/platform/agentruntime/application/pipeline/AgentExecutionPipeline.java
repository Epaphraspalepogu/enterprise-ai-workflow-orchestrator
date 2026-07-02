package com.orchestrator.platform.agentruntime.application.pipeline;

import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.agentruntime.domain.model.AgentDefinition;
import com.orchestrator.platform.agentruntime.domain.model.AgentExecutionResult;
import com.orchestrator.platform.agentruntime.domain.model.AgentInput;

public interface AgentExecutionPipeline {
    AgentExecutionResult execute(AgentDefinition definition, AgentContext context, AgentInput input);
}