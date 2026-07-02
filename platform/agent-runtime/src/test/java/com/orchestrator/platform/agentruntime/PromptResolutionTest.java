package com.orchestrator.platform.agentruntime;

import com.orchestrator.platform.agentruntime.domain.model.AgentCapabilities;
import com.orchestrator.platform.agentruntime.domain.model.AgentConfiguration;
import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.agentruntime.domain.model.AgentDefinition;
import com.orchestrator.platform.agentruntime.domain.model.AgentMetadata;
import com.orchestrator.platform.agentruntime.domain.model.AgentPolicySet;
import com.orchestrator.platform.agentruntime.runtime.DefaultPromptResolutionStage;
import com.orchestrator.platform.coredomain.valueobject.AgentId;
import com.orchestrator.platform.coredomain.valueobject.AgentReference;
import com.orchestrator.platform.coredomain.valueobject.PromptId;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;

class PromptResolutionTest {

    @Test
    void shouldResolveAndRenderPrompt() {
        DefaultPromptResolutionStage stage = new DefaultPromptResolutionStage(
                reference -> reference,
                reference -> new com.orchestrator.platform.agentruntime.prompt.PromptTemplate("p1", "Hello {{tenantId}}", "1.0"),
                (template, variables) -> template.template().replace("{{tenantId}}", String.valueOf(variables.values().get("tenantId"))),
                prompt -> prompt,
                renderedPrompt -> {
                }
        );

        AgentDefinition definition = new AgentDefinition(
                new AgentReference(new AgentId("a-1"), new Version(1, 0, 0)),
                new PromptReference(new PromptId("p-1"), new Version(1, 0, 0)),
                new AgentMetadata("a-1", "Agent", "team", "low", Set.of(), Map.of()),
                new AgentConfiguration(Duration.ofSeconds(10), 2, "default", Map.of()),
                new AgentCapabilities(Set.of(), Set.of(), Set.of(), false),
                new AgentPolicySet(Set.of(), Set.of()),
                Map.of()
        );
        AgentContext context = new AgentContext("e-1", "w-1", "1.0.0", "tenant-123", "u", "t", "c", Map.of(), Instant.now());

        String prompt = stage.resolve(definition, context);

        assertTrue(prompt.contains("tenant-123"));
    }
}