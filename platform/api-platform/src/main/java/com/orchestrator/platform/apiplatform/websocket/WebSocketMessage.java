package com.orchestrator.platform.apiplatform.websocket;

import java.time.Instant;
import java.util.Map;

public record WebSocketMessage(String eventType, String correlationId, Instant timestamp, Map<String, Object> payload) {
    public WebSocketMessage {
        payload = payload == null ? Map.of() : Map.copyOf(payload);
    }
}