package com.orchestrator.platform.executionengine.retry;

import java.time.Duration;

public final class NoRetryStrategy implements RetryStrategy {
    @Override
    public Duration calculateDelay(int attempt, RetryPolicy policy) {
        return Duration.ZERO;
    }
}