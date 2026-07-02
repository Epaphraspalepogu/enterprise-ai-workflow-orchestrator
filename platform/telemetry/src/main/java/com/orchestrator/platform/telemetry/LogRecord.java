package com.orchestrator.platform.telemetry;

import java.util.Map;

public record LogRecord(
        String message,
        String tenantId,
        String correlationId,
        String traceId,
        String resourceId,
        Map<String, Object> context
) {
}