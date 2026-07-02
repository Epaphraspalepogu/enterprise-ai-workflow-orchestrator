package com.orchestrator.platform.knowledgememoryruntime.embedding;

import java.util.Map;

public record EmbeddingMetadata(Map<String, Object> attributes) {
    public EmbeddingMetadata {
        attributes = attributes == null ? Map.of() : Map.copyOf(attributes);
    }
}