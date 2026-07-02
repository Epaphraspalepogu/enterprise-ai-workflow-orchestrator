package com.orchestrator.platform.knowledgememoryruntime;

import com.orchestrator.platform.knowledgememoryruntime.embedding.EmbeddingConfiguration;
import com.orchestrator.platform.knowledgememoryruntime.embedding.EmbeddingMetadata;
import com.orchestrator.platform.knowledgememoryruntime.embedding.EmbeddingModel;
import com.orchestrator.platform.knowledgememoryruntime.embedding.EmbeddingProvider;
import com.orchestrator.platform.knowledgememoryruntime.embedding.EmbeddingRequest;
import com.orchestrator.platform.knowledgememoryruntime.embedding.EmbeddingResponse;
import com.orchestrator.platform.knowledgememoryruntime.indexing.VectorQuery;
import com.orchestrator.platform.knowledgememoryruntime.indexing.VectorResult;
import com.orchestrator.platform.knowledgememoryruntime.indexing.VectorStore;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EmbeddingAndVectorAbstractionsTest {

    @Test
    void shouldSupportEmbeddingProviderContract() {
        EmbeddingProvider provider = request -> new EmbeddingResponse(List.of(List.of(0.1d, 0.2d)), new EmbeddingMetadata(Map.of("provider", "stub")));
        EmbeddingResponse response = provider.embed(new EmbeddingRequest(List.of("hello"), new EmbeddingModel("m1", "stub", 2), new EmbeddingConfiguration("stub", Map.of())));

        assertEquals(1, response.vectors().size());
    }

    @Test
    void shouldSupportVectorStoreContract() {
        VectorStore store = query -> List.of(new VectorResult("r1", 0.9d, Map.of("text", "match")));
        List<VectorResult> results = store.search(new VectorQuery(List.of(0.1d, 0.2d), 5, Map.of()));

        assertEquals(1, results.size());
    }
}