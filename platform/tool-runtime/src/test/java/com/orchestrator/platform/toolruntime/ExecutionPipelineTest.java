package com.orchestrator.platform.toolruntime;

import com.orchestrator.platform.coredomain.valueobject.ToolId;
import com.orchestrator.platform.coredomain.valueobject.ToolReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.toolruntime.domain.model.ToolCapabilities;
import com.orchestrator.platform.toolruntime.domain.model.ToolConfiguration;
import com.orchestrator.platform.toolruntime.domain.model.ToolDefinition;
import com.orchestrator.platform.toolruntime.domain.model.ToolExecutionContext;
import com.orchestrator.platform.toolruntime.domain.model.ToolExecutionResult;
import com.orchestrator.platform.toolruntime.domain.model.ToolMetadata;
import com.orchestrator.platform.toolruntime.domain.model.ToolParameters;
import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.domain.model.ToolResponse;
import com.orchestrator.platform.toolruntime.domain.model.ToolSchema;
import com.orchestrator.platform.toolruntime.domain.model.ToolState;
import com.orchestrator.platform.toolruntime.message.JsonRequestPayload;
import com.orchestrator.platform.toolruntime.message.JsonResponsePayload;
import com.orchestrator.platform.toolruntime.pipeline.DefaultToolExecutionPipeline;
import com.orchestrator.platform.toolruntime.providers.ProviderCapabilities;
import com.orchestrator.platform.toolruntime.providers.ProviderMetadata;
import com.orchestrator.platform.toolruntime.providers.ToolProvider;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExecutionPipelineTest {

    @Test
    void shouldRunStagesInExpectedOrder() {
        List<String> calls = new ArrayList<>();
        DefaultToolExecutionPipeline pipeline = new DefaultToolExecutionPipeline(
                request -> calls.add("authorize"),
                request -> {
                    calls.add("policy");
                    return List.of();
                },
                request -> calls.add("validate"),
                request -> {
                    calls.add("request-transform");
                    return request;
                },
                request -> {
                    calls.add("provider-resolve");
                    return provider();
                },
                (provider, request) -> {
                    calls.add("execute");
                    return new ToolResponse(true, new JsonResponsePayload(Map.of("result", "ok")), "ok", Map.of());
                },
                (request, response) -> calls.add("response-validate"),
                (request, response) -> {
                    calls.add("response-transform");
                    return response;
                },
                (toolId, providerId, result) -> calls.add("telemetry")
        );

        ToolExecutionResult result = pipeline.execute(request());

        assertEquals(ToolState.COMPLETED, result.finalState());
        assertEquals(List.of(
                "authorize",
                "policy",
                "validate",
                "request-transform",
                "provider-resolve",
                "execute",
                "response-validate",
                "response-transform",
                "telemetry"
        ), calls);
    }

    private static ToolProvider provider() {
        return new ToolProvider() {
            @Override
            public ProviderMetadata metadata() {
                return new ProviderMetadata("provider-1", "generic", "1.0.0", Map.of());
            }

            @Override
            public ProviderCapabilities capabilities() {
                return new ProviderCapabilities(Set.of(), Set.of(), false, false);
            }

            @Override
            public boolean supports(ToolRequest request) {
                return true;
            }

            @Override
            public ToolResponse execute(ToolRequest request) {
                return null;
            }
        };
    }

    private static ToolRequest request() {
        ToolDefinition definition = new ToolDefinition(
                new ToolReference(new ToolId("tool-1"), new Version(1, 0, 0)),
                new ToolMetadata("tool-1", "Tool 1", "owner", "generic", "1.0.0", Set.of(), Map.of()),
                new ToolCapabilities(Set.of(), Set.of(), Set.of("application/json"), false, false, false, false),
                new ToolConfiguration(Duration.ofSeconds(5), 2, "generic", Map.of()),
                new ToolSchema("{}", "{}")
        );
        return new ToolRequest(definition,
                new ToolExecutionContext("e", "w", "n", "tenant", "user", "trace", "corr", Map.of(), Instant.now()),
                new ToolParameters(Map.of()),
                new JsonRequestPayload(Map.of("key", "value")),
                Map.of());
    }
}