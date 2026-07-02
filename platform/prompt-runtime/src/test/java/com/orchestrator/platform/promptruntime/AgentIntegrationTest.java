package com.orchestrator.platform.promptruntime;

import com.orchestrator.platform.agentruntime.prompt.PromptTemplate;
import com.orchestrator.platform.coredomain.valueobject.PromptId;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.promptruntime.domain.model.*;
import com.orchestrator.platform.promptruntime.integration.agent.AgentPromptResolverBridge;
import com.orchestrator.platform.promptruntime.integration.agent.AgentPromptVersionResolverBridge;
import com.orchestrator.platform.promptruntime.registry.PromptRegistry;
import com.orchestrator.platform.promptruntime.versioning.PromptVersionHistory;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AgentIntegrationTest {

    @Test
    void shouldBridgeAgentPromptInterfaces() {
        PromptRegistry registry = new PromptRegistry() {
            @Override
            public PromptDefinition resolve(PromptReference reference) {
                return definition(reference);
            }

            @Override
            public PromptVersionHistory history(String promptId) {
                return new PromptVersionHistory(List.of());
            }

            @Override
            public List<PromptDefinition> listByCategory(String category) {
                return List.of();
            }
        };

        AgentPromptResolverBridge resolverBridge = new AgentPromptResolverBridge(registry);
        AgentPromptVersionResolverBridge versionResolverBridge = new AgentPromptVersionResolverBridge();

        PromptReference reference = new PromptReference(new PromptId("p1"), new Version(1, 0, 0));
        PromptTemplate template = resolverBridge.resolve(reference);

        assertEquals("Hello {{name}}", template.template());
        assertEquals(reference, versionResolverBridge.resolveRuntimeReference(reference));
    }

    private static PromptDefinition definition(PromptReference reference) {
        return new PromptDefinition(reference,
                new PromptMetadata("p1", "Greeting", "owner", PromptCategory.AGENT, new PromptTags(java.util.Set.of()), "d", Map.of()),
            new com.orchestrator.platform.promptruntime.domain.model.PromptTemplate("t1", "Hello {{name}}", "basic"),
                new PromptVersion(new Version(1, 0, 0), PromptLifecycleState.PUBLISHED, Instant.now(), "u", "c"),
                List.of());
    }
}