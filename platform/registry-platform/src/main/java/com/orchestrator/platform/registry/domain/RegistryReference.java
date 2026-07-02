package com.orchestrator.platform.registry.domain;

import com.orchestrator.platform.coredomain.valueobject.Version;

public record RegistryReference(
        String assetId,
        RegistryCategory category,
        Version version,
        String organizationId,
        String workspaceId
) {
}