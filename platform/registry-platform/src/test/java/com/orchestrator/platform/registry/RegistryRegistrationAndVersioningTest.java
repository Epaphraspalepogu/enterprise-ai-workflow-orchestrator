package com.orchestrator.platform.registry;

import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.registry.domain.*;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class RegistryRegistrationAndVersioningTest {

    @Test
    void shouldRegisterSearchPublishAndRollbackEntries() {
        InMemoryRegistry registry = new InMemoryRegistry();
        RegistryReference referenceV1 = new RegistryReference("asset-1", RegistryCategory.AGENT, new Version(1, 0, 0), "org", "ws");
        RegistryEntry<String> entryV1 = entry(referenceV1, "payload-v1", RegistryState.DRAFT);

        registry.register(entryV1);
        RegistrySearchResult<String> searchResult = registry.search(new RegistrySearchRequest("asset", null, null, 0, 10));

        assertEquals(1, searchResult.total());
        assertEquals("payload-v1", registry.resolve(referenceV1).orElseThrow().asset());

        registry.publish(referenceV1);
        assertEquals(RegistryState.PUBLISHED, registry.resolve(referenceV1).orElseThrow().state());

        RegistryReference referenceV2 = new RegistryReference("asset-1", RegistryCategory.AGENT, new Version(2, 0, 0), "org", "ws");
        registry.register(entry(referenceV2, "payload-v2", RegistryState.DRAFT));
        registry.rollback("asset-1", new Version(1, 0, 0), "rollback");

        assertEquals("payload-v1", registry.resolve(referenceV1).orElseThrow().asset());
        assertEquals(2, registry.versions("asset-1").size());
        assertEquals(2, registry.snapshot().entries().size());
    }

    private static RegistryEntry<String> entry(RegistryReference reference, String payload, RegistryState state) {
        return new RegistryEntry<>(
                reference,
                new RegistryMetadata("asset", "desc", new RegistryOwner("owner", "user", "org", "ws"),
                        new RegistryPermissions(Set.of(), Set.of(), Set.of(), Set.of(), Set.of()),
                        reference.category(), new RegistryTags(Set.of("tag")), Instant.now(), Instant.now(), Map.of()),
                new RegistryVersion(reference.version(), Instant.now(), "owner", false, false),
                state,
                payload,
                List.of()
        );
    }

    private static final class InMemoryRegistry implements Registry<String> {
        private final Map<RegistryReference, RegistryEntry<String>> entries = new HashMap<>();

        @Override
        public RegistryEntry<String> register(RegistryEntry<String> entry) {
            entries.put(entry.reference(), entry);
            return entry;
        }

        @Override
        public RegistryEntry<String> update(RegistryEntry<String> entry) {
            entries.put(entry.reference(), entry);
            return entry;
        }

        @Override
        public RegistryEntry<String> publish(RegistryReference reference) {
            RegistryEntry<String> existing = entries.get(reference);
            RegistryEntry<String> published = new RegistryEntry<>(existing.reference(), existing.metadata(), existing.version(), RegistryState.PUBLISHED, existing.asset(), existing.dependencies());
            entries.put(reference, published);
            return published;
        }

        @Override
        public RegistryEntry<String> deprecate(RegistryReference reference, String reason) {
            RegistryEntry<String> existing = entries.get(reference);
            RegistryEntry<String> deprecated = new RegistryEntry<>(existing.reference(), existing.metadata(), existing.version(), RegistryState.DEPRECATED, existing.asset(), existing.dependencies());
            entries.put(reference, deprecated);
            return deprecated;
        }

        @Override
        public RegistryEntry<String> archive(RegistryReference reference, String reason) {
            RegistryEntry<String> existing = entries.get(reference);
            RegistryEntry<String> archived = new RegistryEntry<>(existing.reference(), existing.metadata(), existing.version(), RegistryState.ARCHIVED, existing.asset(), existing.dependencies());
            entries.put(reference, archived);
            return archived;
        }

        @Override
        public void delete(RegistryReference reference) {
            entries.remove(reference);
        }

        @Override
        public Optional<RegistryEntry<String>> resolve(RegistryReference reference) {
            return Optional.ofNullable(entries.get(reference));
        }

        @Override
        public RegistrySearchResult<String> search(RegistrySearchRequest request) {
            List<RegistryEntry<String>> result = entries.values().stream().toList();
            return new RegistrySearchResult<>(result, result.size(), request.offset(), request.limit());
        }

        @Override
        public List<RegistryEntry<String>> versions(String assetId) {
            return entries.values().stream().filter(entry -> entry.reference().assetId().equals(assetId)).toList();
        }

        @Override
        public RegistryEntry<String> rollback(String assetId, Version targetVersion, String reason) {
            return entries.values().stream()
                    .filter(entry -> entry.reference().assetId().equals(assetId) && entry.reference().version().equals(targetVersion))
                    .findFirst()
                    .orElseThrow();
        }

        @Override
        public RegistrySnapshot<String> snapshot() {
            List<RegistryEntry<String>> snapshotEntries = entries.values().stream().toList();
            return new RegistrySnapshot<>(Instant.now(), "tester", statistics(), snapshotEntries);
        }

        @Override
        public RegistryStatistics statistics() {
            long published = entries.values().stream().filter(entry -> entry.state() == RegistryState.PUBLISHED).count();
            return new RegistryStatistics(entries.size(), published, 0, 0, 1, 1);
        }
    }
}