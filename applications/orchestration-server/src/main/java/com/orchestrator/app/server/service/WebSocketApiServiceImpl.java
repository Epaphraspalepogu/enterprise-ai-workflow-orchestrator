package com.orchestrator.app.server.service;

import com.orchestrator.platform.apiplatform.service.WebSocketApiService;
import com.orchestrator.platform.apiplatform.websocket.WebSocketChannel;
import com.orchestrator.platform.apiplatform.websocket.WebSocketMessage;
import org.springframework.stereotype.Service;

@Service
public class WebSocketApiServiceImpl implements WebSocketApiService {

    @Override
    public void publish(WebSocketChannel channel, WebSocketMessage message) {
        // RC1 demo mode: accepted and no-op.
    }

    @Override
    public String subscribe(WebSocketChannel channel, String subscriberId) {
        return channel.name().toLowerCase() + "-" + subscriberId;
    }

    @Override
    public void unsubscribe(String subscriptionId) {
        // RC1 demo mode: accepted and no-op.
    }
}
