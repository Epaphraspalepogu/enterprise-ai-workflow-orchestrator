package com.orchestrator.platform.knowledgememoryruntime.embedding;

import java.util.Map;

public record EmbeddingConfiguration(String provider, Map<String, Object> options) {
    public EmbeddingConfiguration {
        options = options == null ? Map.of() : Map.copyOf(options);
    }
}