package com.orchestrator.platform.common.util;

import java.time.Instant;

public interface TimeProvider {
    Instant now();
}