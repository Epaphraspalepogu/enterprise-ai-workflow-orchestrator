package com.orchestrator.platform.toolruntime.security;

public interface AuthorizationService {
    void authorize(AuthorizationContext context);
}