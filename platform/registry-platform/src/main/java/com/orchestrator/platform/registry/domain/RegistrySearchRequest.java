package com.orchestrator.platform.registry.domain;

public record RegistrySearchRequest(
        String query,
        RegistryFilter filter,
        RegistrySort sort,
        int offset,
        int limit
) {
}