package com.orchestrator.platform.agentruntime.domain.model;

import com.orchestrator.platform.coredomain.valueobject.AgentReference;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;

import java.util.Map;

public record AgentDefinition(
        AgentReference reference,
        PromptReference promptReference,
        AgentMetadata metadata,
        AgentConfiguration configuration,
        AgentCapabilities capabilities,
        AgentPolicySet policies,
        Map<String, AgentVariable> variables
) {
}