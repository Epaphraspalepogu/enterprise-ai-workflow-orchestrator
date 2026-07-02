package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.util.Map;

public record IndexDefinition(String indexId, String collectionId, String strategy, Map<String, Object> options) {
    public IndexDefinition {
        options = options == null ? Map.of() : Map.copyOf(options);
    }
}