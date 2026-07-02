package com.orchestrator.platform.common.constants;

public final class PlatformConstants {

    public static final String API_BASE_PATH_V1 = "/api/v1";
    public static final String HEADER_REQUEST_ID = "X-Request-Id";
    public static final String HEADER_CORRELATION_ID = "X-Correlation-Id";
    public static final String HEADER_TRACE_ID = "X-Trace-Id";
    public static final String HEADER_IDEMPOTENCY_KEY = "Idempotency-Key";
    public static final String MDC_CORRELATION_ID = "correlation_id";
    public static final String MDC_TRACE_ID = "trace_id";
    public static final String MDC_TENANT_ID = "tenant_id";

    private PlatformConstants() {
    }
}