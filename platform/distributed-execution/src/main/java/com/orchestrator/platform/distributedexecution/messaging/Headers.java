package com.orchestrator.platform.distributedexecution.messaging;

import java.util.Map;

public record Headers(Map<String, String> values) {
    public Headers {
        values = values == null ? Map.of() : Map.copyOf(values);
    }
}