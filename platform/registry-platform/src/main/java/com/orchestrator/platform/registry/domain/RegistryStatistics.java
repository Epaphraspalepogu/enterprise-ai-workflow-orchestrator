package com.orchestrator.platform.registry.domain;

public record RegistryStatistics(
        long totalAssets,
        long publishedAssets,
        long deprecatedAssets,
        long archivedAssets,
        long distinctOwners,
        long distinctTags
) {
}