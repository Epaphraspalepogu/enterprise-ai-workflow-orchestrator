package com.orchestrator.platform.toolruntime.domain.model;

import java.time.Duration;
import java.util.Map;

public record ToolConfiguration(
        Duration timeout,
        int maxRetries,
        String providerType,
        Map<String, Object> options
) {
}