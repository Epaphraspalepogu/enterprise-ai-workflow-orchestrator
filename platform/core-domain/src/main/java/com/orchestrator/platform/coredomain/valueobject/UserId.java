package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record UserId(String value) {
    public UserId {
        requireNonBlank(value, "userId");
    }
}