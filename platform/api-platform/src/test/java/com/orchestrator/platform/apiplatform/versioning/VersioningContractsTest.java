package com.orchestrator.platform.apiplatform.versioning;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VersioningContractsTest {

    @Test
    void shouldCheckVersionCompatibilityAndDeprecation() {
        ApiVersion consumer = new ApiVersion("v1", VersioningStrategy.URI);
        ApiVersion provider = new ApiVersion("v1", VersioningStrategy.URI);
        CompatibilityChecker checker = (consumerVersion, providerVersion) ->
                consumerVersion.value().equals(providerVersion.value()) && consumerVersion.strategy() == providerVersion.strategy();

        DeprecationPolicy policy = new DeprecationPolicy(
                "v1",
                Instant.parse("2026-01-01T00:00:00Z"),
                Instant.parse("2026-06-01T00:00:00Z"),
                "https://docs/migrate/v2"
        );

        assertTrue(checker.isCompatible(consumer, provider));
        assertEquals("v1", policy.version());
        assertEquals(VersioningStrategy.URI, consumer.strategy());
    }
}