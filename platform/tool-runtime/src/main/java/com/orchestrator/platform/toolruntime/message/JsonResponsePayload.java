package com.orchestrator.platform.toolruntime.message;

import java.util.Map;

public record JsonResponsePayload(Map<String, Object> body) implements ResponsePayload {
    public JsonResponsePayload {
        body = body == null ? Map.of() : Map.copyOf(body);
    }

    @Override
    public PayloadType type() {
        return PayloadType.JSON;
    }
}