package com.orchestrator.platform.knowledgememoryruntime;

import com.orchestrator.platform.knowledgememoryruntime.chunking.ChunkingStrategy;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.Chunk;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.Document;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.Metadata;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.Categories;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.Tags;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.SearchResult;
import com.orchestrator.platform.knowledgememoryruntime.ranking.RankingStrategy;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RankingAndChunkingContractsTest {

    @Test
    void shouldSupportChunkingContract() {
        ChunkingStrategy strategy = document -> List.of(new Chunk("c1", document.content(), new Metadata(Map.of()), 1));
        Document document = new Document("d1", "Doc", "content", new Metadata(Map.of()), new Tags(Set.of()), new Categories(Set.of()), List.of());

        List<Chunk> chunks = strategy.chunk(document);

        assertEquals(1, chunks.size());
    }

    @Test
    void shouldSupportRankingContract() {
        RankingStrategy ranking = candidates -> candidates.stream().sorted((a, b) -> Double.compare(b.score(), a.score())).toList();
        List<SearchResult> results = ranking.rank(List.of(
                new SearchResult("1", "s1", "low", 0.3d, new Metadata(Map.of())),
                new SearchResult("2", "s2", "high", 0.9d, new Metadata(Map.of()))));

        assertEquals("high", results.get(0).text());
    }
}