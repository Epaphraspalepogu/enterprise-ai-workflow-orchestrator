package com.orchestrator.platform.agentruntime.domain.model;

import java.time.Instant;

public record AgentSession(
        String sessionId,
        AgentContext context,
        AgentState state,
        Instant createdAt,
        Instant updatedAt
) {
}