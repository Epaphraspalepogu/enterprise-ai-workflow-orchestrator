package com.orchestrator.platform.apiplatform.websocket;

public interface WebSocketPublisher {
    void publish(WebSocketChannel channel, WebSocketMessage message);
}