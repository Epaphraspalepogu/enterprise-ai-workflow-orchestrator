package com.orchestrator.platform.telemetry;

import com.orchestrator.platform.common.constants.PlatformConstants;
import org.slf4j.MDC;

import java.util.Optional;

public final class CorrelationContext {

    private CorrelationContext() {
    }

    public static void put(String tenantId, String correlationId, String traceId) {
        putIfNotBlank(PlatformConstants.MDC_TENANT_ID, tenantId);
        putIfNotBlank(PlatformConstants.MDC_CORRELATION_ID, correlationId);
        putIfNotBlank(PlatformConstants.MDC_TRACE_ID, traceId);
    }

    public static Optional<String> correlationId() {
        return Optional.ofNullable(MDC.get(PlatformConstants.MDC_CORRELATION_ID));
    }

    public static Optional<String> traceId() {
        return Optional.ofNullable(MDC.get(PlatformConstants.MDC_TRACE_ID));
    }

    public static void clear() {
        MDC.remove(PlatformConstants.MDC_TENANT_ID);
        MDC.remove(PlatformConstants.MDC_CORRELATION_ID);
        MDC.remove(PlatformConstants.MDC_TRACE_ID);
    }

    private static void putIfNotBlank(String key, String value) {
        if (value != null && !value.isBlank()) {
            MDC.put(key, value);
        }
    }
}