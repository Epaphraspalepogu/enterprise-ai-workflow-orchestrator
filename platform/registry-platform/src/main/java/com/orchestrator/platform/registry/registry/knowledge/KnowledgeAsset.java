package com.orchestrator.platform.registry.registry.knowledge;

import java.util.Map;
import java.util.Set;

public record KnowledgeAsset(
        String collectionName,
        Set<String> documentIds,
        String indexType,
        String embeddingModel,
        Map<String, String> retrievalMetadata,
        Set<String> policies
) {
    public KnowledgeAsset {
        documentIds = documentIds == null ? Set.of() : Set.copyOf(documentIds);
        retrievalMetadata = retrievalMetadata == null ? Map.of() : Map.copyOf(retrievalMetadata);
        policies = policies == null ? Set.of() : Set.copyOf(policies);
    }
}