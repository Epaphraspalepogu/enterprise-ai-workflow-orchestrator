package com.orchestrator.platform.apiplatform.integration;

import com.orchestrator.platform.agentruntime.runtime.AgentRuntime;
import com.orchestrator.platform.knowledgememoryruntime.runtime.KnowledgeMemoryRuntime;
import com.orchestrator.platform.promptruntime.runtime.PromptRuntime;
import com.orchestrator.platform.registry.discovery.RegistryDiscoveryService;
import com.orchestrator.platform.toolruntime.discovery.ToolDiscoveryService;
import com.orchestrator.platform.toolruntime.runtime.ToolRuntime;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class IntegrationGatewayContractsTest {

    @Test
    void shouldExposeRuntimeGatewayContracts() {
        AgentRuntime agentRuntime = (definition, context, input) -> null;
        ToolRuntime toolRuntime = request -> null;
        ToolDiscoveryService toolDiscoveryService = request -> null;
        PromptRuntime promptRuntime = (definition, variables, context) -> null;
        KnowledgeMemoryRuntime knowledgeRuntime = request -> null;
        RegistryDiscoveryService registryDiscoveryService = request -> null;

        AgentGateway agentGateway = () -> agentRuntime;
        ToolGateway toolGateway = new ToolGateway() {
            @Override
            public ToolRuntime runtime() {
                return toolRuntime;
            }

            @Override
            public ToolDiscoveryService discoveryService() {
                return toolDiscoveryService;
            }
        };
        PromptGateway promptGateway = () -> promptRuntime;
        KnowledgeGateway knowledgeGateway = () -> knowledgeRuntime;
        RegistryGateway registryGateway = () -> registryDiscoveryService;

        assertNotNull(agentGateway.runtime());
        assertNotNull(toolGateway.discoveryService());
        assertNotNull(promptGateway.runtime());
        assertNotNull(knowledgeGateway.runtime());
        assertNotNull(registryGateway.discoveryService());
    }
}