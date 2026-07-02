package com.orchestrator.platform.agentruntime.policy;

import com.orchestrator.platform.agentruntime.domain.model.AgentDefinition;
import com.orchestrator.platform.agentruntime.domain.model.AgentInput;

import java.util.Map;

public record PolicyContext(AgentDefinition definition, AgentInput input, Map<String, Object> runtimeFacts) {
    public PolicyContext {
        runtimeFacts = runtimeFacts == null ? Map.of() : Map.copyOf(runtimeFacts);
    }
}