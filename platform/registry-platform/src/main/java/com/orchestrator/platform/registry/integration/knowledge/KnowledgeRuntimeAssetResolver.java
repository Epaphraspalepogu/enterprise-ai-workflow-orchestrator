package com.orchestrator.platform.registry.integration.knowledge;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public interface KnowledgeRuntimeAssetResolver {
    List<RegistryReference> resolveCollections(String query, int limit);
}