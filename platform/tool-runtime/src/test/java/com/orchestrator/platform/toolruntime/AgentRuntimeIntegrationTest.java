package com.orchestrator.platform.toolruntime;

import com.orchestrator.platform.agentruntime.tool.ToolCapability;
import com.orchestrator.platform.agentruntime.tool.ToolContext;
import com.orchestrator.platform.agentruntime.tool.ToolPolicy;
import com.orchestrator.platform.agentruntime.tool.ToolRequest;
import com.orchestrator.platform.agentruntime.tool.ToolResponse;
import com.orchestrator.platform.toolruntime.discovery.ToolDiscoveryRequest;
import com.orchestrator.platform.toolruntime.discovery.ToolDiscoveryService;
import com.orchestrator.platform.toolruntime.domain.model.ToolCapabilities;
import com.orchestrator.platform.toolruntime.domain.model.ToolConfiguration;
import com.orchestrator.platform.toolruntime.domain.model.ToolDefinition;
import com.orchestrator.platform.toolruntime.domain.model.ToolMetadata;
import com.orchestrator.platform.toolruntime.domain.model.ToolSchema;
import com.orchestrator.platform.toolruntime.integration.agent.AgentToolDiscoveryBridge;
import com.orchestrator.platform.toolruntime.integration.agent.AgentToolExecutorBridge;
import com.orchestrator.platform.toolruntime.runtime.ToolRuntime;
import com.orchestrator.platform.coredomain.valueobject.ToolId;
import com.orchestrator.platform.coredomain.valueobject.ToolReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AgentRuntimeIntegrationTest {

    @Test
    void shouldExposeDiscoveryAndExecutionThroughAgentInterfaces() {
        ToolDefinition definition = definition();
        ToolDiscoveryService discoveryService = request -> List.of(definition);
        ToolRuntime toolRuntime = request -> com.orchestrator.platform.toolruntime.domain.model.ToolExecutionResult.success(
                new com.orchestrator.platform.toolruntime.domain.model.ToolResponse(true, new com.orchestrator.platform.toolruntime.message.JsonResponsePayload(Map.of("status", "ok")), "done", Map.of()),
                com.orchestrator.platform.toolruntime.domain.model.ToolStatistics.empty());

        AgentToolDiscoveryBridge discoveryBridge = new AgentToolDiscoveryBridge(discoveryService);
        AgentToolExecutorBridge executorBridge = new AgentToolExecutorBridge(toolRuntime, discoveryService);

        List<ToolCapability> capabilities = discoveryBridge.resolveCapabilities(
                new ToolContext("exec-1", "node-1", Map.of()),
                new ToolPolicy(Set.of(), false)
        );
        ToolResponse response = executorBridge.execute(new ToolRequest("tool-1", Map.of("arg", 1), new ToolContext("exec-1", "node-1", Map.of())));

        assertEquals(1, capabilities.size());
        assertEquals("ok", response.output().get("status"));
    }

    private static ToolDefinition definition() {
        return new ToolDefinition(
                new ToolReference(new ToolId("tool-1"), new Version(1, 0, 0)),
                new ToolMetadata("tool-1", "Tool 1", "owner", "generic", "1.0.0", Set.of(), Map.of()),
                new ToolCapabilities(Set.of(), Set.of(), Set.of("application/json"), false, false, false, false),
                new ToolConfiguration(Duration.ofSeconds(5), 2, "generic", Map.of()),
                new ToolSchema("{}", "{}")
        );
    }
}