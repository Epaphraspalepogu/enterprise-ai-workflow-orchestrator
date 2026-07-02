package com.orchestrator.platform.agentruntime.domain.model;

import java.util.Map;

public record AgentOutput(Map<String, Object> payload, String reasoning, double confidenceScore) {
    public AgentOutput {
        payload = payload == null ? Map.of() : Map.copyOf(payload);
    }
}