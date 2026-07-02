package com.orchestrator.platform.executionengine.retry;

import java.time.Duration;

public final class FixedRetryStrategy implements RetryStrategy {
    @Override
    public Duration calculateDelay(int attempt, RetryPolicy policy) {
        return policy.initialDelay();
    }
}