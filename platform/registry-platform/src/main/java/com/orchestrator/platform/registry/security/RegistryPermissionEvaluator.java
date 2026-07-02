package com.orchestrator.platform.registry.security;

import com.orchestrator.platform.registry.domain.RegistryReference;

public interface RegistryPermissionEvaluator {
    boolean hasPermission(RegistrySecurityContext securityContext, RegistryReference reference, String permission);
}