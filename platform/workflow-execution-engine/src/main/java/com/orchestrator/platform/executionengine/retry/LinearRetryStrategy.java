package com.orchestrator.platform.executionengine.retry;

import java.time.Duration;

public final class LinearRetryStrategy implements RetryStrategy {
    @Override
    public Duration calculateDelay(int attempt, RetryPolicy policy) {
        return policy.initialDelay().multipliedBy(Math.max(attempt, 1));
    }
}