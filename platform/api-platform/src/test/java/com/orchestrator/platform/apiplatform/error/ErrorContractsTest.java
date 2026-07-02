package com.orchestrator.platform.apiplatform.error;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ErrorContractsTest {

    @Test
    void shouldRepresentStandardApiErrorModel() {
        ApiErrorDetails detail = new ApiErrorDetails("invalid input", Map.of("field", "name"));
        ApiErrorModel model = new ApiErrorModel(
                ApiErrorCode.VALIDATION_ERROR,
                "req-1",
                Instant.parse("2026-01-01T00:00:00Z"),
                List.of(detail)
        );

        assertEquals(ApiErrorCode.VALIDATION_ERROR, model.code());
        assertEquals("req-1", model.correlationId());
        assertEquals("name", model.errors().get(0).context().get("field"));
    }
}