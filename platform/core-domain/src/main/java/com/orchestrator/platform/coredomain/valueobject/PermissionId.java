package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record PermissionId(String value) {
    public PermissionId {
        requireNonBlank(value, "permissionId");
    }
}