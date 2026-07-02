package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record ExecutionId(String value) {
    public ExecutionId {
        requireNonBlank(value, "executionId");
    }
}