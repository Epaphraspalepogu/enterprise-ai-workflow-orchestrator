package com.orchestrator.platform.api;

import java.util.Map;

public record APIError(
        String code,
        String message,
        Map<String, Object> details,
        String requestId
) {
}