package com.orchestrator.platform.knowledgememoryruntime.embedding;

import java.util.List;

public record EmbeddingResponse(List<List<Double>> vectors, EmbeddingMetadata metadata) {
    public EmbeddingResponse {
        vectors = vectors == null ? List.of() : List.copyOf(vectors);
    }
}