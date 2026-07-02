package com.orchestrator.platform.knowledgememoryruntime.embedding;

public interface EmbeddingProvider {
    EmbeddingResponse embed(EmbeddingRequest request);
}