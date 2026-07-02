package com.orchestrator.platform.apiplatform.security.authorization;

import java.util.Map;

public record AuthorizationContext(String userId, String organizationId, String workspaceId, String projectId, Map<String, String> attributes) {
    public AuthorizationContext {
        attributes = attributes == null ? Map.of() : Map.copyOf(attributes);
    }
}