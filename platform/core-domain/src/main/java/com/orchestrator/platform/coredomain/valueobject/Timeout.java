package com.orchestrator.platform.coredomain.valueobject;

import java.time.Duration;

public record Timeout(Duration value) {
    public Timeout {
        if (value == null || value.isZero() || value.isNegative()) {
            throw new IllegalArgumentException("timeout must be positive");
        }
    }
}