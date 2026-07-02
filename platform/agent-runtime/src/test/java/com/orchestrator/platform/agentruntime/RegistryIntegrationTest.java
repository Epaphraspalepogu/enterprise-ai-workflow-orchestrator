package com.orchestrator.platform.agentruntime;

import com.orchestrator.platform.agentruntime.integration.registry.RegistryBackedPromptResolver;
import com.orchestrator.platform.agentruntime.integration.registry.RegistryBackedPromptVersionResolver;
import com.orchestrator.platform.agentruntime.integration.registry.RegistryBackedToolResolver;
import com.orchestrator.platform.agentruntime.prompt.PromptTemplate;
import com.orchestrator.platform.agentruntime.tool.ToolCapability;
import com.orchestrator.platform.agentruntime.tool.ToolContext;
import com.orchestrator.platform.agentruntime.tool.ToolPolicy;
import com.orchestrator.platform.coredomain.valueobject.PromptId;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.registry.discovery.VersionResolver;
import com.orchestrator.platform.registry.domain.RegistryCategory;
import com.orchestrator.platform.registry.domain.RegistryEntry;
import com.orchestrator.platform.registry.domain.RegistryMetadata;
import com.orchestrator.platform.registry.domain.RegistryOwner;
import com.orchestrator.platform.registry.domain.RegistryPermissions;
import com.orchestrator.platform.registry.domain.RegistryReference;
import com.orchestrator.platform.registry.domain.RegistryState;
import com.orchestrator.platform.registry.domain.RegistryTags;
import com.orchestrator.platform.registry.domain.RegistryVersion;
import com.orchestrator.platform.registry.registry.prompt.PromptRegistry;
import com.orchestrator.platform.registry.registry.tool.ToolRegistry;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RegistryIntegrationTest {

    @Test
    void shouldResolvePromptAndToolCapabilitiesThroughRegistryContracts() {
        PromptTemplate template = new PromptTemplate("prompt-1", "Hello {{name}}", "1.0.0");
        PromptRegistry<PromptTemplate> promptRegistry = new PromptRegistry<>() {
            @Override
            public PromptTemplate resolve(PromptReference reference) {
                return template;
            }

            @Override
            public List<PromptTemplate> listByCategory(String category) {
                return List.of(template);
            }
        };
        ToolRegistry<ToolCapability> toolRegistry = new ToolRegistry<>() {
            @Override
            public List<RegistryEntry<ToolCapability>> discoverByCapability(String capability, int limit) {
                return List.of(entry(new ToolCapability("search", "search tool")));
            }

            @Override
            public boolean isProviderSupported(RegistryReference reference, String provider) {
                return true;
            }

            @Override
            public boolean isCompatible(RegistryReference reference, String runtimeVersion) {
                return true;
            }

            @Override
            public RegistryEntry<ToolCapability> register(RegistryEntry<ToolCapability> entry) { return entry; }
            @Override
            public RegistryEntry<ToolCapability> update(RegistryEntry<ToolCapability> entry) { return entry; }
            @Override
            public RegistryEntry<ToolCapability> publish(RegistryReference reference) { return entry(new ToolCapability("search", "search tool")); }
            @Override
            public RegistryEntry<ToolCapability> deprecate(RegistryReference reference, String reason) { return entry(new ToolCapability("search", "search tool")); }
            @Override
            public RegistryEntry<ToolCapability> archive(RegistryReference reference, String reason) { return entry(new ToolCapability("search", "search tool")); }
            @Override
            public void delete(RegistryReference reference) { }
            @Override
            public Optional<RegistryEntry<ToolCapability>> resolve(RegistryReference reference) { return Optional.of(entry(new ToolCapability("search", "search tool"))); }
            @Override
            public com.orchestrator.platform.registry.domain.RegistrySearchResult<ToolCapability> search(com.orchestrator.platform.registry.domain.RegistrySearchRequest request) { return new com.orchestrator.platform.registry.domain.RegistrySearchResult<>(List.of(entry(new ToolCapability("search", "search tool"))), 1, 0, 10); }
            @Override
            public List<RegistryEntry<ToolCapability>> versions(String assetId) { return List.of(entry(new ToolCapability("search", "search tool"))); }
            @Override
            public RegistryEntry<ToolCapability> rollback(String assetId, Version targetVersion, String reason) { return entry(new ToolCapability("search", "search tool")); }
            @Override
            public com.orchestrator.platform.registry.domain.RegistrySnapshot<ToolCapability> snapshot() { return new com.orchestrator.platform.registry.domain.RegistrySnapshot<>(Instant.now(), "test", new com.orchestrator.platform.registry.domain.RegistryStatistics(1, 0, 0, 0, 1, 1), List.of(entry(new ToolCapability("search", "search tool")))); }
            @Override
            public com.orchestrator.platform.registry.domain.RegistryStatistics statistics() { return new com.orchestrator.platform.registry.domain.RegistryStatistics(1, 0, 0, 0, 1, 1); }
        };
        VersionResolver versionResolver = new VersionResolver() {
            @Override
            public Optional<RegistryReference> resolveVersion(RegistryReference reference) {
                return Optional.of(reference);
            }

            @Override
            public Optional<RegistryReference> resolveLatest(String assetId) {
                return Optional.empty();
            }

            @Override
            public Optional<RegistryReference> resolveCompatible(String assetId, Version minimumVersion) {
                return Optional.empty();
            }
        };

        RegistryBackedPromptResolver promptResolver = new RegistryBackedPromptResolver(promptRegistry);
        RegistryBackedPromptVersionResolver promptVersionResolver = new RegistryBackedPromptVersionResolver(versionResolver);
        RegistryBackedToolResolver toolResolver = new RegistryBackedToolResolver(toolRegistry);

        PromptReference promptReference = new PromptReference(new PromptId("prompt-1"), new Version(1, 0, 0));
        assertEquals("prompt-1", promptResolver.resolve(promptReference).promptId());
        assertEquals(promptReference, promptVersionResolver.resolveRuntimeReference(promptReference));
        assertEquals(1, toolResolver.resolveCapabilities(new ToolContext("exec", "node", Map.of()), new ToolPolicy(Set.of("search"), false)).size());
    }

    private static RegistryEntry<ToolCapability> entry(ToolCapability capability) {
        RegistryReference reference = new RegistryReference("tool-1", RegistryCategory.TOOL, new Version(1, 0, 0), "org", "ws");
        return new RegistryEntry<>(
                reference,
                new RegistryMetadata("tool", "desc", new RegistryOwner("owner", "user", "org", "ws"), new RegistryPermissions(Set.of(), Set.of(), Set.of(), Set.of(), Set.of()), RegistryCategory.TOOL, new RegistryTags(Set.of()), Instant.now(), Instant.now(), Map.of()),
                new RegistryVersion(reference.version(), Instant.now(), "owner", false, false),
                RegistryState.PUBLISHED,
                capability,
                List.of()
        );
    }
}