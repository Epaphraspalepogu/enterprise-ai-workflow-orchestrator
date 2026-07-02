package com.orchestrator.platform.promptruntime.domain.model;

public record PromptStatistics(long renderCount, long failureCount, long averageTokens, long optimizationSavings) {
    public static PromptStatistics empty() {
        return new PromptStatistics(0L, 0L, 0L, 0L);
    }
}