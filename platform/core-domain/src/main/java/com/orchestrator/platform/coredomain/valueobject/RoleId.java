package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record RoleId(String value) {
    public RoleId {
        requireNonBlank(value, "roleId");
    }
}