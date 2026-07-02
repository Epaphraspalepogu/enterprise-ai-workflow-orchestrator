package com.orchestrator.platform.apiplatform.security.authentication;

import java.util.Set;

public record Identity(String userId, Set<String> groups, String organizationId, String workspaceId, String projectId) {
    public Identity {
        groups = groups == null ? Set.of() : Set.copyOf(groups);
    }
}