package com.orchestrator.platform.apiplatform.security.authorization;

import java.util.Set;

public record Role(String roleId, Set<Permission> permissions) {
    public Role {
        permissions = permissions == null ? Set.of() : Set.copyOf(permissions);
    }
}