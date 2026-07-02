package com.orchestrator.platform.agentruntime.domain.model;

import java.time.Duration;
import java.util.Map;

public record AgentConfiguration(
        Duration timeout,
        int maxRetries,
        String defaultModelPolicy,
        Map<String, Object> options
) {
}