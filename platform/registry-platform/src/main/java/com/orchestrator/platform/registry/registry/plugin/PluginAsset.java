package com.orchestrator.platform.registry.registry.plugin;

import java.util.Map;
import java.util.Set;

public record PluginAsset(
        String pluginName,
        String pluginVersion,
        Set<String> compatibleRuntimes,
        Set<String> dependencies,
        Map<String, String> marketplaceMetadata
) {
    public PluginAsset {
        compatibleRuntimes = compatibleRuntimes == null ? Set.of() : Set.copyOf(compatibleRuntimes);
        dependencies = dependencies == null ? Set.of() : Set.copyOf(dependencies);
        marketplaceMetadata = marketplaceMetadata == null ? Map.of() : Map.copyOf(marketplaceMetadata);
    }
}