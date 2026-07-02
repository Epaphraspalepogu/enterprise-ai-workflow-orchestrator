package com.orchestrator.platform.apiplatform.controller;

import com.orchestrator.platform.api.StandardResponse;
import com.orchestrator.platform.apiplatform.service.WebSocketApiService;
import com.orchestrator.platform.apiplatform.websocket.WebSocketChannel;
import com.orchestrator.platform.apiplatform.websocket.WebSocketMessage;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/ws")
public class WebSocketController {

    private final WebSocketApiService webSocketApiService;

    public WebSocketController(WebSocketApiService webSocketApiService) {
        this.webSocketApiService = webSocketApiService;
    }

    @PostMapping("/{channel}/publish")
    public void publish(@PathVariable WebSocketChannel channel, @RequestBody WebSocketMessage message) {
        webSocketApiService.publish(channel, message);
    }

    @PostMapping("/{channel}/subscribe")
    public StandardResponse<String> subscribe(@PathVariable WebSocketChannel channel, @RequestParam String subscriberId) {
        return new StandardResponse<>(webSocketApiService.subscribe(channel, subscriberId));
    }

    @DeleteMapping("/subscriptions/{subscriptionId}")
    public void unsubscribe(@PathVariable String subscriptionId) {
        webSocketApiService.unsubscribe(subscriptionId);
    }
}