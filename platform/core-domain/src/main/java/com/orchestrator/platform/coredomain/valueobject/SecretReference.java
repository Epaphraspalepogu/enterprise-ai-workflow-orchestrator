package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record SecretReference(String key, WorkspaceId workspaceId) {
    public SecretReference {
        requireNonBlank(key, "secretKey");
        if (workspaceId == null) {
            throw new IllegalArgumentException("workspaceId must not be null");
        }
    }
}