package com.orchestrator.platform.toolruntime.security;

import java.util.Set;

public record AuthorizationContext(String tenantId, String userId, String toolId, Set<String> permissions) {
}