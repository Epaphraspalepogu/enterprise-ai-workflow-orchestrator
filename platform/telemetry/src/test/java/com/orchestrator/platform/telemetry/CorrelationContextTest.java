package com.orchestrator.platform.telemetry;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class CorrelationContextTest {

    @Test
    void shouldStoreAndReadContext() {
        CorrelationContext.put("ten_1", "corr_1", "trace_1");

        assertTrue(CorrelationContext.correlationId().isPresent());
        assertTrue(CorrelationContext.traceId().isPresent());
        CorrelationContext.clear();
    }
}