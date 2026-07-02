package com.orchestrator.platform.common.util;

import java.time.Instant;

public final class SystemTimeProvider implements TimeProvider {
    @Override
    public Instant now() {
        return Instant.now();
    }
}