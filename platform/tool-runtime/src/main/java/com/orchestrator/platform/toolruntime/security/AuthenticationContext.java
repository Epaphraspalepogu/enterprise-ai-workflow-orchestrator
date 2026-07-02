package com.orchestrator.platform.toolruntime.security;

public record AuthenticationContext(String tenantId, String userId, Credentials credentials) {
}