package com.orchestrator.platform.coredomain.valueobject;

public record AgentReference(AgentId agentId, Version version) {
    public AgentReference {
        if (agentId == null || version == null) {
            throw new IllegalArgumentException("agentId and version must not be null");
        }
    }
}