package com.orchestrator.platform.apiplatform.service;

import com.orchestrator.platform.apiplatform.websocket.WebSocketChannel;
import com.orchestrator.platform.apiplatform.websocket.WebSocketMessage;

public interface WebSocketApiService {
    void publish(WebSocketChannel channel, WebSocketMessage message);

    String subscribe(WebSocketChannel channel, String subscriberId);

    void unsubscribe(String subscriptionId);
}