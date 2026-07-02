package com.orchestrator.platform.registry.discovery;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;
import java.util.Map;

public record DiscoveryResult(
        List<RegistryReference> references,
        Map<RegistryReference, Double> relevanceScores
) {
}