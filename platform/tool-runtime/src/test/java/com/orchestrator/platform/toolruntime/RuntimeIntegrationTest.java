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
import com.orchestrator.platform.toolruntime.domain.model.ToolSchema;
import com.orchestrator.platform.toolruntime.message.JsonRequestPayload;
import com.orchestrator.platform.toolruntime.message.JsonResponsePayload;
import com.orchestrator.platform.toolruntime.pipeline.ToolExecutionPipeline;
import com.orchestrator.platform.toolruntime.runtime.DefaultToolRuntime;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RuntimeIntegrationTest {

    @Test
    void shouldDelegateRuntimeToPipeline() {
        ToolExecutionPipeline pipeline = request -> ToolExecutionResult.success(
                new com.orchestrator.platform.toolruntime.domain.model.ToolResponse(true, new JsonResponsePayload(Map.of("ok", true)), "done", Map.of()),
                com.orchestrator.platform.toolruntime.domain.model.ToolStatistics.empty());
        DefaultToolRuntime runtime = new DefaultToolRuntime(pipeline);

        ToolExecutionResult result = runtime.execute(request());

        assertEquals(true, result.response().success());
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