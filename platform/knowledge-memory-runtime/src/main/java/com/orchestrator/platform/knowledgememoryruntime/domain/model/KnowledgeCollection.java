package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.util.List;

public record KnowledgeCollection(String collectionId, String name, List<Document> documents) {
    public KnowledgeCollection {
        documents = documents == null ? List.of() : List.copyOf(documents);
    }
}