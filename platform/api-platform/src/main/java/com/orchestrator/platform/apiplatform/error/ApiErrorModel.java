package com.orchestrator.platform.apiplatform.error;

import java.time.Instant;
import java.util.List;

public record ApiErrorModel(ApiErrorCode code, String correlationId, Instant timestamp, List<ApiErrorDetails> errors) {
    public ApiErrorModel {
        errors = errors == null ? List.of() : List.copyOf(errors);
    }
}