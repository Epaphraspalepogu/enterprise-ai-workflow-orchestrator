package com.orchestrator.platform.apiplatform.controller;

import com.orchestrator.platform.api.StandardResponse;
import com.orchestrator.platform.apiplatform.graphql.GraphQLMutation;
import com.orchestrator.platform.apiplatform.graphql.GraphQLQuery;
import com.orchestrator.platform.apiplatform.graphql.GraphQLSubscription;
import com.orchestrator.platform.apiplatform.service.GraphQLApiService;
import com.orchestrator.platform.apiplatform.service.WebSocketApiService;
import com.orchestrator.platform.apiplatform.websocket.WebSocketChannel;
import com.orchestrator.platform.apiplatform.websocket.WebSocketMessage;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GraphQlAndWebSocketControllerTest {

    @Test
    void shouldExposeGraphQlContracts() {
        GraphQLApiService service = new GraphQLApiService() {
            @Override
            public Map<String, Object> query(GraphQLQuery query) {
                return Map.of("operation", query.name());
            }

            @Override
            public Map<String, Object> mutation(GraphQLMutation mutation) {
                return Map.of("operation", mutation.name());
            }

            @Override
            public String subscription(GraphQLSubscription subscription) {
                return "sub-" + subscription.name();
            }
        };

        GraphQLController controller = new GraphQLController(service);
        StandardResponse<Map<String, Object>> query = controller.query(new GraphQLQuery("workflows", "{ workflows { id } }", Map.of()));
        StandardResponse<Map<String, Object>> mutation = controller.mutation(new GraphQLMutation("startExecution", "mutation { startExecution }", Map.of()));
        StandardResponse<String> subscription = controller.subscription(new GraphQLSubscription("executionUpdates", "subscription { executionUpdates }"));

        assertEquals("workflows", query.data().get("operation"));
        assertEquals("startExecution", mutation.data().get("operation"));
        assertEquals("sub-executionUpdates", subscription.data());
    }

    @Test
    void shouldExposeWebSocketContracts() {
        WebSocketApiService service = new WebSocketApiService() {
            @Override
            public void publish(WebSocketChannel channel, WebSocketMessage message) {
            }

            @Override
            public String subscribe(WebSocketChannel channel, String subscriberId) {
                return channel.name() + ":" + subscriberId;
            }

            @Override
            public void unsubscribe(String subscriptionId) {
            }
        };

        WebSocketController controller = new WebSocketController(service);
        controller.publish(WebSocketChannel.EXECUTION_UPDATES, new WebSocketMessage("execution.started", "c-1", Instant.now(), Map.of("id", "exe-1")));
        String subscriptionId = controller.subscribe(WebSocketChannel.EXECUTION_UPDATES, "user-1").data();

        assertTrue(subscriptionId.contains("user-1"));
        assertTrue(subscriptionId.contains("EXECUTION_UPDATES"));
    }
}