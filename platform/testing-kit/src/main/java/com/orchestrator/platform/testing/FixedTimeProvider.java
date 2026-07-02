package com.orchestrator.platform.testing;

import com.orchestrator.platform.common.util.TimeProvider;

import java.time.Instant;

public final class FixedTimeProvider implements TimeProvider {

    private final Instant now;

    public FixedTimeProvider(Instant now) {
        this.now = now;
    }

    @Override
    public Instant now() {
        return now;
    }
}