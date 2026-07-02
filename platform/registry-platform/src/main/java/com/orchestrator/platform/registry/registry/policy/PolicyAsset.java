package com.orchestrator.platform.registry.registry.policy;

import java.util.Map;

public record PolicyAsset(PolicyScope scope, String policyName, String policyExpression, Map<String, String> metadata) {
    public PolicyAsset {
        metadata = metadata == null ? Map.of() : Map.copyOf(metadata);
    }
}