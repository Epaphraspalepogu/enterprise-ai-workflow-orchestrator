package com.orchestrator.platform.apiplatform.security.authorization;

public interface AuthorizationService {
    boolean isAllowed(AuthorizationContext context, Permission permission, String resourceId);
}