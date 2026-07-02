package com.orchestrator.platform.apiplatform.error;

import java.util.Map;

public record ApiErrorDetails(String message, Map<String, Object> context) {
    public ApiErrorDetails {
        context = context == null ? Map.of() : Map.copyOf(context);
    }
}