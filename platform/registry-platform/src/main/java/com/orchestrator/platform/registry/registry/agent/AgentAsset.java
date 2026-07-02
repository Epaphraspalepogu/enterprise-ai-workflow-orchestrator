package com.orchestrator.platform.registry.registry.agent;

import java.util.Map;
import java.util.Set;

public record AgentAsset(
        String name,
        String description,
        Set<String> capabilities,
        Set<String> supportedModalities,
        Map<String, String> modelRoutingHints
) {
    public AgentAsset {
        capabilities = capabilities == null ? Set.of() : Set.copyOf(capabilities);
        supportedModalities = supportedModalities == null ? Set.of() : Set.copyOf(supportedModalities);
        modelRoutingHints = modelRoutingHints == null ? Map.of() : Map.copyOf(modelRoutingHints);
    }
}