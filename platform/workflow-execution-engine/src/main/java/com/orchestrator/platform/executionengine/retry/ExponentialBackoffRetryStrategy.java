package com.orchestrator.platform.executionengine.retry;

import java.time.Duration;

public final class ExponentialBackoffRetryStrategy implements RetryStrategy {
    @Override
    public Duration calculateDelay(int attempt, RetryPolicy policy) {
        long multiplier = 1L << Math.max(0, attempt - 1);
        return policy.initialDelay().multipliedBy(multiplier);
    }
}