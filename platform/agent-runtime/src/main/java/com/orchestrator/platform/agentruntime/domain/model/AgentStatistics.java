package com.orchestrator.platform.agentruntime.domain.model;

import java.time.Duration;

public record AgentStatistics(
        long inputTokens,
        long outputTokens,
        Duration latency,
        double estimatedCost,
        int toolCalls,
        int memoryReads,
        int memoryWrites
) {
    public static AgentStatistics empty() {
        return new AgentStatistics(0L, 0L, Duration.ZERO, 0.0d, 0, 0, 0);
    }
}