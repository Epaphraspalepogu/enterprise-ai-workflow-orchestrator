package com.orchestrator.platform.executionengine.retry;

import java.time.Duration;

public interface RetryStrategy {
    Duration calculateDelay(int attempt, RetryPolicy policy);
}