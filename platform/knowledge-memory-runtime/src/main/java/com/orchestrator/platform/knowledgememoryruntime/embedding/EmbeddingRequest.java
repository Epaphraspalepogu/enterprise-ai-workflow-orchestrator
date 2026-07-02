package com.orchestrator.platform.knowledgememoryruntime.embedding;

import java.util.List;

public record EmbeddingRequest(List<String> texts, EmbeddingModel model, EmbeddingConfiguration configuration) {
    public EmbeddingRequest {
        texts = texts == null ? List.of() : List.copyOf(texts);
    }
}