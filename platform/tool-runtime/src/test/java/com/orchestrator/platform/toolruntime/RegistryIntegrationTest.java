package com.orchestrator.platform.toolruntime;

import com.orchestrator.platform.coredomain.valueobject.ToolId;
import com.orchestrator.platform.coredomain.valueobject.ToolReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.registry.domain.*;
import com.orchestrator.platform.registry.registry.tool.ToolRegistry;
import com.orchestrator.platform.toolruntime.discovery.ToolDiscoveryRequest;
import com.orchestrator.platform.toolruntime.domain.model.*;
import com.orchestrator.platform.toolruntime.integration.registry.RegistryBackedToolDiscoveryService;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RegistryIntegrationTest {

    @Test
    void shouldDiscoverToolsFromRegistryContracts() {
        ToolDefinition tool = new ToolDefinition(
                new ToolReference(new ToolId("tool-1"), new Version(1, 0, 0)),
                new ToolMetadata("tool-1", "Tool", "owner", "category", "1.0", Set.of("safe"), Map.of()),
                new ToolCapabilities(Set.of("query"), Set.of(), Set.of(), false, false, false, false),
                new ToolConfiguration(Duration.ofSeconds(10), 1, "provider-a", Map.of()),
                new ToolSchema("{}", "{}")
        );
        ToolRegistry<ToolDefinition> registry = new StubToolRegistry(tool);
        RegistryBackedToolDiscoveryService discoveryService = new RegistryBackedToolDiscoveryService(registry);

        List<ToolDefinition> discovered = discoveryService.discover(new ToolDiscoveryRequest(Set.of("safe"), Set.of("category"), "provider-a"));

        assertEquals(1, discovered.size());
        assertEquals("tool-1", discovered.getFirst().reference().toolId().value());
    }

    private static final class StubToolRegistry implements ToolRegistry<ToolDefinition> {
        private final ToolDefinition tool;

        private StubToolRegistry(ToolDefinition tool) {
            this.tool = tool;
        }

        @Override
        public List<RegistryEntry<ToolDefinition>> discoverByCapability(String capability, int limit) {
            return List.of(entry(tool));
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
        public RegistryEntry<ToolDefinition> register(RegistryEntry<ToolDefinition> entry) { return entry; }
        @Override
        public RegistryEntry<ToolDefinition> update(RegistryEntry<ToolDefinition> entry) { return entry; }
        @Override
        public RegistryEntry<ToolDefinition> publish(RegistryReference reference) { return entry(tool); }
        @Override
        public RegistryEntry<ToolDefinition> deprecate(RegistryReference reference, String reason) { return entry(tool); }
        @Override
        public RegistryEntry<ToolDefinition> archive(RegistryReference reference, String reason) { return entry(tool); }
        @Override
        public void delete(RegistryReference reference) { }
        @Override
        public Optional<RegistryEntry<ToolDefinition>> resolve(RegistryReference reference) { return Optional.of(entry(tool)); }
        @Override
        public RegistrySearchResult<ToolDefinition> search(RegistrySearchRequest request) { return new RegistrySearchResult<>(List.of(entry(tool)), 1, 0, 100); }
        @Override
        public List<RegistryEntry<ToolDefinition>> versions(String assetId) { return List.of(entry(tool)); }
        @Override
        public RegistryEntry<ToolDefinition> rollback(String assetId, Version targetVersion, String reason) { return entry(tool); }
        @Override
        public RegistrySnapshot<ToolDefinition> snapshot() { return new RegistrySnapshot<>(Instant.now(), "tester", statistics(), List.of(entry(tool))); }
        @Override
        public RegistryStatistics statistics() { return new RegistryStatistics(1, 1, 0, 0, 1, 1); }

        private RegistryEntry<ToolDefinition> entry(ToolDefinition value) {
            RegistryReference reference = new RegistryReference("tool-1", RegistryCategory.TOOL, new Version(1, 0, 0), "org", "ws");
            return new RegistryEntry<>(
                    reference,
                    new RegistryMetadata("tool", "desc", new RegistryOwner("owner", "user", "org", "ws"), new RegistryPermissions(Set.of(), Set.of(), Set.of(), Set.of(), Set.of()), RegistryCategory.TOOL, new RegistryTags(Set.of("safe")), Instant.now(), Instant.now(), Map.of()),
                    new RegistryVersion(reference.version(), Instant.now(), "owner", true, false),
                    RegistryState.PUBLISHED,
                    value,
                    List.of()
            );
        }
    }
}