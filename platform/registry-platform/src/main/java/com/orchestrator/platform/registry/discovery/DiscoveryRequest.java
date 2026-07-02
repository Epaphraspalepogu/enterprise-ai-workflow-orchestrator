package com.orchestrator.platform.registry.discovery;

import com.orchestrator.platform.registry.domain.RegistryCategory;
import com.orchestrator.platform.registry.domain.RegistryFilter;

import java.util.Set;

public record DiscoveryRequest(
        Set<RegistryCategory> categories,
        Set<String> capabilities,
        RegistryFilter filter,
        String query
) {
}