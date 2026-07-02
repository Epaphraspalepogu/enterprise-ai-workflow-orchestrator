package com.orchestrator.platform.apiplatform.security.authorization;

import java.util.Map;

public record AbacPolicy(String policyId, Map<String, String> attributes) {
    public AbacPolicy {
        attributes = attributes == null ? Map.of() : Map.copyOf(attributes);
    }
}