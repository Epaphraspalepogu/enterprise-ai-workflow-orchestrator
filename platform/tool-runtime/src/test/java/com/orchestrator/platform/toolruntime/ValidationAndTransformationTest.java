package com.orchestrator.platform.toolruntime;

import com.orchestrator.platform.coredomain.valueobject.ToolId;
import com.orchestrator.platform.coredomain.valueobject.ToolReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.toolruntime.domain.model.ToolCapabilities;
import com.orchestrator.platform.toolruntime.domain.model.ToolConfiguration;
import com.orchestrator.platform.toolruntime.domain.model.ToolDefinition;
import com.orchestrator.platform.toolruntime.domain.model.ToolExecutionContext;
import com.orchestrator.platform.toolruntime.domain.model.ToolMetadata;
import com.orchestrator.platform.toolruntime.domain.model.ToolParameters;
import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.domain.model.ToolResponse;
import com.orchestrator.platform.toolruntime.domain.model.ToolSchema;
import com.orchestrator.platform.toolruntime.message.JsonRequestPayload;
import com.orchestrator.platform.toolruntime.message.JsonResponsePayload;
import com.orchestrator.platform.toolruntime.runtime.DefaultParameterValidationStage;
import com.orchestrator.platform.toolruntime.runtime.DefaultRequestTransformationStage;
import com.orchestrator.platform.toolruntime.runtime.DefaultResponseTransformationStage;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ValidationAndTransformationTest {

    @Test
    void shouldValidateAndTransformRequestAndResponse() {
        ToolRequest request = request();
        DefaultParameterValidationStage validationStage = new DefaultParameterValidationStage(List.of(req -> {
            if (!req.headers().containsKey("tenant")) {
                throw new IllegalStateException("missing tenant header");
            }
        }));
        DefaultRequestTransformationStage requestStage = new DefaultRequestTransformationStage(List.of(req ->
                new ToolRequest(req.definition(), req.context(), req.parameters(), req.payload(), Map.of("tenant", "t1"))));
        DefaultResponseTransformationStage responseStage = new DefaultResponseTransformationStage(List.of((req, response) ->
                new ToolResponse(response.success(), response.payload(), "transformed", response.metadata())));

        ToolRequest transformed = requestStage.transform(request);
        validationStage.validate(transformed);
        ToolResponse response = responseStage.transform(transformed,
                new ToolResponse(true, new JsonResponsePayload(Map.of("ok", true)), "raw", Map.of()));

        assertEquals("transformed", response.message());
        assertEquals("t1", transformed.headers().get("tenant"));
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