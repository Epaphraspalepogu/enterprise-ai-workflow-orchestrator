package com.orchestrator.platform.security;

import java.util.Set;

public record AuthenticatedUser(
        String subject,
        String tenantId,
        Set<Role> roles,
        Set<Permission> permissions,
        Set<String> scopes
) implements Principal {
}