package com.orchestrator.platform.registry.security;

import java.util.Set;

public record RegistrySecurityContext(String principalId, Set<String> roles, String organizationId, String workspaceId) {
    public RegistrySecurityContext {
        roles = roles == null ? Set.of() : Set.copyOf(roles);
    }
}