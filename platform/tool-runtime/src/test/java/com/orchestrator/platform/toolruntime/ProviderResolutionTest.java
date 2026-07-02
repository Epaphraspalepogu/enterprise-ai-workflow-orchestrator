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
import com.orchestrator.platform.toolruntime.domain.model.ToolSchema;
import com.orchestrator.platform.toolruntime.message.JsonRequestPayload;
import com.orchestrator.platform.toolruntime.providers.ProviderCapabilities;
import com.orchestrator.platform.toolruntime.providers.ProviderMetadata;
import com.orchestrator.platform.toolruntime.providers.ToolProvider;
import com.orchestrator.platform.toolruntime.providers.ToolProviderRegistry;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProviderResolutionTest {

    @Test
    void shouldResolveMatchingProvider() {
        ToolProvider provider = new StubProvider();
        ToolProviderRegistry registry = new ToolProviderRegistry(List.of(provider));

        ToolProvider resolved = registry.resolve(request());

        assertEquals("provider-1", resolved.metadata().providerId());
    }

    private static ToolRequest request() {
        ToolDefinition definition = new ToolDefinition(
                new ToolReference(new ToolId("tool-1"), new Version(1, 0, 0)),
                new ToolMetadata("tool-1", "Tool 1", "owner", "generic", "1.0.0", Set.of(), Map.of()),
                new ToolCapabilities(Set.of("http"), Set.of("invoke"), Set.of("application/json"), false, false, false, false),
                new ToolConfiguration(Duration.ofSeconds(5), 2, "generic", Map.of()),
                new ToolSchema("{}", "{}")
        );
        return new ToolRequest(
                definition,
                new ToolExecutionContext("e", "w", "n", "t", "u", "tr", "c", Map.of(), Instant.now()),
                new ToolParameters(Map.of()),
                new JsonRequestPayload(Map.of("x", 1)),
                Map.of());
    }

    private static final class StubProvider implements ToolProvider {
        @Override
        public ProviderMetadata metadata() {
            return new ProviderMetadata("provider-1", "generic", "1.0.0", Map.of());
        }

        @Override
        public ProviderCapabilities capabilities() {
            return new ProviderCapabilities(Set.of("http"), Set.of("invoke"), false, false);
        }

        @Override
        public boolean supports(ToolRequest request) {
            return true;
        }

        @Override
        public com.orchestrator.platform.toolruntime.domain.model.ToolResponse execute(ToolRequest request) {
            return null;
        }
    }
}