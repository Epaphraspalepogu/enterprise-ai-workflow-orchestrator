package com.orchestrator.platform.agentruntime.modelrouting;

import java.util.Map;

public record ModelResponse(
        String text,
        Map<String, Object> structuredOutput,
        long inputTokens,
        long outputTokens,
        double estimatedCost
) {
    public ModelResponse {
        structuredOutput = structuredOutput == null ? Map.of() : Map.copyOf(structuredOutput);
    }
}