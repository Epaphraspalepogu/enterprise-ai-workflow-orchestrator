package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record ProjectId(String value) {
    public ProjectId {
        requireNonBlank(value, "projectId");
    }
}