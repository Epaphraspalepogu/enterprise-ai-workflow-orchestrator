package com.orchestrator.platform.toolruntime.message;

import java.util.Map;

public record JsonRequestPayload(Map<String, Object> body) implements RequestPayload {
    public JsonRequestPayload {
        body = body == null ? Map.of() : Map.copyOf(body);
    }

    @Override
    public PayloadType type() {
        return PayloadType.JSON;
    }
}