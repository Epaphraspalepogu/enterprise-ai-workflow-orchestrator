package com.orchestrator.platform.registry.registry.tool;

import java.util.Map;
import java.util.Set;

public record ToolAsset(
        String name,
        String description,
        Set<String> capabilities,
        Set<String> providers,
        Set<String> supportedAuthSchemes,
        Map<String, String> compatibility
) {
    public ToolAsset {
        capabilities = capabilities == null ? Set.of() : Set.copyOf(capabilities);
        providers = providers == null ? Set.of() : Set.copyOf(providers);
        supportedAuthSchemes = supportedAuthSchemes == null ? Set.of() : Set.copyOf(supportedAuthSchemes);
        compatibility = compatibility == null ? Map.of() : Map.copyOf(compatibility);
    }
}