package com.orchestrator.platform.agentruntime.runtime;

import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.agentruntime.domain.model.AgentDefinition;
import com.orchestrator.platform.agentruntime.domain.model.AgentExecutionResult;
import com.orchestrator.platform.agentruntime.domain.model.AgentInput;

public interface AgentRuntime {
    AgentExecutionResult execute(AgentDefinition definition, AgentContext context, AgentInput input);
}