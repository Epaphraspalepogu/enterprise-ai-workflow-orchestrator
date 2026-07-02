package com.orchestrator.platform.registry.registry.model;

import java.util.Map;
import java.util.Set;

public record ModelAsset(
        String modelName,
        String modelType,
        Set<String> capabilities,
        int contextWindow,
        Map<String, String> costMetadata,
        Map<String, String> latencyMetadata,
        boolean available,
        Set<String> providerCompatibility
) {
    public ModelAsset {
        capabilities = capabilities == null ? Set.of() : Set.copyOf(capabilities);
        costMetadata = costMetadata == null ? Map.of() : Map.copyOf(costMetadata);
        latencyMetadata = latencyMetadata == null ? Map.of() : Map.copyOf(latencyMetadata);
        providerCompatibility = providerCompatibility == null ? Set.of() : Set.copyOf(providerCompatibility);
    }
}