package com.orchestrator.platform.security;

public interface AuthorizationProvider {
    boolean isAuthorized(Principal principal, Permission permission, String resourceTenantId);
}