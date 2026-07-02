package com.orchestrator.platform.executionengine.timeout;

import java.time.Duration;

public record TimeoutPolicy(Duration nodeTimeout, Duration executionTimeout, Duration globalTimeout) {
    public TimeoutPolicy {
        if (nodeTimeout == null || executionTimeout == null || globalTimeout == null) {
            throw new IllegalArgumentException("all timeout values must be provided");
        }
    }
}