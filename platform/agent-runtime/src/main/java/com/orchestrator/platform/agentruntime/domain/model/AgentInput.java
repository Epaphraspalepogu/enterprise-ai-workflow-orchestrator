package com.orchestrator.platform.agentruntime.domain.model;

import java.util.Map;

public record AgentInput(Map<String, Object> payload, Map<String, Object> attributes) {
    public AgentInput {
        payload = payload == null ? Map.of() : Map.copyOf(payload);
        attributes = attributes == null ? Map.of() : Map.copyOf(attributes);
    }
}