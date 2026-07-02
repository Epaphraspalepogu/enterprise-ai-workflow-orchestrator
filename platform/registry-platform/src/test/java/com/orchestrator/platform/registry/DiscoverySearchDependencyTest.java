package com.orchestrator.platform.registry;

import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.registry.dependencies.DependencyGraph;
import com.orchestrator.platform.registry.dependencies.DependencyGraphService;
import com.orchestrator.platform.registry.dependencies.DependencyNode;
import com.orchestrator.platform.registry.discovery.*;
import com.orchestrator.platform.registry.domain.RegistryCategory;
import com.orchestrator.platform.registry.domain.RegistryFilter;
import com.orchestrator.platform.registry.domain.RegistryReference;
import com.orchestrator.platform.registry.search.*;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class DiscoverySearchDependencyTest {

    @Test
    void shouldSupportDiscoverySearchAndDependencyContracts() {
        RegistryReference reference = new RegistryReference("tool-1", RegistryCategory.TOOL, new Version(1, 0, 0), "org", "ws");
        RegistryDiscoveryService discoveryService = request -> new DiscoveryResult(List.of(reference), Map.of(reference, 0.95));
        CapabilityResolver capabilityResolver = ref -> Set.of("query", "transform");
        CompatibilityChecker compatibilityChecker = (source, target) -> true;
        com.orchestrator.platform.registry.discovery.DependencyResolver dependencyResolver = ref -> List.of();
        VersionResolver versionResolver = new VersionResolver() {
            @Override
            public Optional<RegistryReference> resolveVersion(RegistryReference requestedReference) {
                return Optional.of(requestedReference);
            }

            @Override
            public Optional<RegistryReference> resolveLatest(String assetId) {
                return Optional.of(reference);
            }

            @Override
            public Optional<RegistryReference> resolveCompatible(String assetId, Version minimumVersion) {
                return Optional.of(reference);
            }
        };
        ReferenceResolver referenceResolver = expression -> Optional.of(reference);

        FullTextSearch fullTextSearch = (text, categories, limit) -> List.of(reference);
        MetadataSearch metadataSearch = (metadata, limit) -> List.of(reference);
        CapabilitySearch capabilitySearch = (capabilities, limit) -> List.of(reference);
        TagSearch tagSearch = (tags, limit) -> List.of(reference);
        CategorySearch categorySearch = (category, limit) -> List.of(reference);
        DependencySearch dependencySearch = (dependency, limit) -> List.of(reference);
        SemanticSearch semanticSearch = (query, categories, limit) -> List.of(reference);

        DependencyGraphService graphService = new DependencyGraphService() {
            @Override
            public DependencyGraph buildGraph(RegistryReference root) {
                return new DependencyGraph(List.of(new DependencyNode(root, List.of())));
            }

            @Override
            public List<RegistryReference> findDependents(RegistryReference target) {
                return List.of(reference);
            }

            @Override
            public boolean hasCycles(RegistryReference root) {
                return false;
            }
        };

        DiscoveryResult result = discoveryService.discover(new DiscoveryRequest(Set.of(RegistryCategory.TOOL), Set.of("query"), new RegistryFilter(Set.of(), Set.of(), Set.of(), null, Map.of()), "query"));
        assertEquals(1, result.references().size());
        assertTrue(capabilityResolver.resolveCapabilities(reference).contains("query"));
        assertTrue(compatibilityChecker.isCompatible(reference, reference));
        assertTrue(dependencyResolver.resolveDependencies(reference).isEmpty());
        assertTrue(versionResolver.resolveLatest("tool-1").isPresent());
        assertTrue(referenceResolver.resolve("tool-1@1.0.0").isPresent());

        assertEquals(1, fullTextSearch.search("tool", List.of(RegistryCategory.TOOL), 10).size());
        assertEquals(1, metadataSearch.searchByMetadata(Map.of("owner", "x"), 10).size());
        assertEquals(1, capabilitySearch.searchByCapabilities(Set.of("query"), 10).size());
        assertEquals(1, tagSearch.searchByTags(Set.of("tag"), 10).size());
        assertEquals(1, categorySearch.searchByCategory(RegistryCategory.TOOL, 10).size());
        assertEquals(1, dependencySearch.searchByDependency(reference, 10).size());
        assertEquals(1, semanticSearch.searchByMeaning("find query tools", List.of(RegistryCategory.TOOL), 10).size());

        assertFalse(graphService.hasCycles(reference));
        assertEquals(1, graphService.findDependents(reference).size());
        assertEquals(1, graphService.buildGraph(reference).roots().size());
    }
}