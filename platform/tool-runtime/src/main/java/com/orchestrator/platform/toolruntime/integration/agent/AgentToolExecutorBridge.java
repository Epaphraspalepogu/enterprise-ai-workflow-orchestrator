package com.orchestrator.platform.toolruntime.integration.agent;

import com.orchestrator.platform.agentruntime.tool.ToolContext;
import com.orchestrator.platform.agentruntime.tool.ToolExecutor;
import com.orchestrator.platform.agentruntime.tool.ToolRequest;
import com.orchestrator.platform.agentruntime.tool.ToolResponse;
import com.orchestrator.platform.toolruntime.discovery.ToolDiscoveryService;
import com.orchestrator.platform.toolruntime.domain.model.ToolDefinition;
import com.orchestrator.platform.toolruntime.domain.model.ToolExecutionContext;
import com.orchestrator.platform.toolruntime.domain.model.ToolExecutionResult;
import com.orchestrator.platform.toolruntime.domain.model.ToolParameters;
import com.orchestrator.platform.toolruntime.message.JsonRequestPayload;
import com.orchestrator.platform.toolruntime.message.JsonResponsePayload;
import com.orchestrator.platform.toolruntime.runtime.ToolRuntime;

import java.time.Instant;
import java.util.Map;
import java.util.Set;

public final class AgentToolExecutorBridge implements ToolExecutor {

    private final ToolRuntime toolRuntime;
    private final ToolDiscoveryService toolDiscoveryService;

    public AgentToolExecutorBridge(ToolRuntime toolRuntime, ToolDiscoveryService toolDiscoveryService) {
        this.toolRuntime = toolRuntime;
        this.toolDiscoveryService = toolDiscoveryService;
    }

    @Override
    public ToolResponse execute(ToolRequest request) {
        ToolDefinition definition = toolDiscoveryService.discover(
                        new com.orchestrator.platform.toolruntime.discovery.ToolDiscoveryRequest(Set.of(), Set.of(), null)).stream()
                .filter(tool -> tool.metadata().toolId().equals(request.toolId()))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("tool not found: " + request.toolId()));

        ToolExecutionContext context = new ToolExecutionContext(
                request.context().executionId(),
                "workflow",
                request.context().nodeId(),
                "tenant",
                "user",
                "trace",
                "correlation",
                request.context().variables(),
                Instant.now()
        );
        com.orchestrator.platform.toolruntime.domain.model.ToolRequest runtimeRequest =
                new com.orchestrator.platform.toolruntime.domain.model.ToolRequest(
                        definition,
                        context,
                        new ToolParameters(Map.of()),
                        new JsonRequestPayload(request.arguments()),
                        Map.of()
                );
        ToolExecutionResult result = toolRuntime.execute(runtimeRequest);

        Map<String, Object> output = result.response().payload() instanceof JsonResponsePayload json ? json.body() : Map.of();
        return new ToolResponse(result.finalState() == com.orchestrator.platform.toolruntime.domain.model.ToolState.COMPLETED, output, result.message());
    }
}