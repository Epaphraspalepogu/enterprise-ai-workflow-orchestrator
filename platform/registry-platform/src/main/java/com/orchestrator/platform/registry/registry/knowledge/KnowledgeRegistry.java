package com.orchestrator.platform.registry.registry.knowledge;

import com.orchestrator.platform.registry.domain.Registry;
import com.orchestrator.platform.registry.domain.RegistryEntry;

import java.util.List;

public interface KnowledgeRegistry<T> extends Registry<T> {
    List<RegistryEntry<T>> findByCollection(String collectionName);

    List<RegistryEntry<T>> findByEmbeddingModel(String embeddingModel);
}