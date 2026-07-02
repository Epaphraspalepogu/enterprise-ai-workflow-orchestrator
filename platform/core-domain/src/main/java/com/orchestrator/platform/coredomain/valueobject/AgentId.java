package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record AgentId(String value) {
    public AgentId {
        requireNonBlank(value, "agentId");
    }
}