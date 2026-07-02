package com.orchestrator.platform.executionengine.retry;

import java.time.Duration;

public record RetryPolicy(int maxAttempts, Duration initialDelay, RetryStrategyType strategyType) {
    public RetryPolicy {
        if (maxAttempts < 0) {
            throw new IllegalArgumentException("maxAttempts must be non-negative");
        }
        if (initialDelay == null || initialDelay.isNegative()) {
            throw new IllegalArgumentException("initialDelay must be non-negative");
        }
        if (strategyType == null) {
            throw new IllegalArgumentException("strategyType must not be null");
        }
    }
}