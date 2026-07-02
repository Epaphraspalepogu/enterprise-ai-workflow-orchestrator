package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record WorkspaceId(String value) {
    public WorkspaceId {
        requireNonBlank(value, "workspaceId");
    }
}