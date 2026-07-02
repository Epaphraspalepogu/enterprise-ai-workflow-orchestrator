package com.orchestrator.platform.agentruntime.modelrouting;

import java.util.Map;

public record ModelConfiguration(
        double temperature,
        int maxTokens,
        String latencyTier,
        String costTier,
        Map<String, Object> providerOptions
) {
}