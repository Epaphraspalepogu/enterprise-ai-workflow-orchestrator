package com.orchestrator.platform.toolruntime.security;

public interface TokenProvider {
    String token(AuthenticationContext authenticationContext);
}