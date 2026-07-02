package com.orchestrator.platform.coredomain.valueobject;

import java.time.Duration;

public record RetryPolicy(int maxAttempts, Duration initialDelay, BackoffMode backoffMode) {
    public RetryPolicy {
        if (maxAttempts < 1) {
            throw new IllegalArgumentException("maxAttempts must be at least 1");
        }
        if (initialDelay == null || initialDelay.isNegative()) {
            throw new IllegalArgumentException("initialDelay must be non-negative");
        }
        if (backoffMode == null) {
            throw new IllegalArgumentException("backoffMode must not be null");
        }
    }

    public enum BackoffMode {
        FIXED,
        EXPONENTIAL,
        JITTERED
    }
}