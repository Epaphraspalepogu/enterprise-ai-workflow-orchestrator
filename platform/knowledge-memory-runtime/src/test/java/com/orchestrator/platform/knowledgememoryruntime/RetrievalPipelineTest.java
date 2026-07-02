package com.orchestrator.platform.knowledgememoryruntime;

import com.orchestrator.platform.knowledgememoryruntime.context.ContextRequest;
import com.orchestrator.platform.knowledgememoryruntime.context.RuntimeContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryEntry;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryKind;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryStatus;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.SearchResult;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.Metadata;
import com.orchestrator.platform.knowledgememoryruntime.retrieval.DefaultRetrievalPipeline;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RetrievalPipelineTest {

    @Test
    void shouldExecutePipelineInOrder() {
        List<String> calls = new ArrayList<>();
        DefaultRetrievalPipeline pipeline = new DefaultRetrievalPipeline(
                request -> {
                    calls.add("memory");
                    return new MemoryContext(List.of(new MemoryEntry("e1", MemoryKind.CONVERSATION, Map.of("text", "m1"), java.util.Set.of(), Instant.now(), Instant.now(), MemoryStatus.ACTIVE)), Map.of(), "summary");
                },
                request -> {
                    calls.add("knowledge");
                    return new RetrievalContext(request.query(), List.of(new SearchResult("r1", "s1", "doc1", 0.9d, new Metadata(Map.of()))), Map.of());
                },
                retrievalContext -> {
                    calls.add("ranking");
                    return retrievalContext;
                },
                memoryContext -> {
                    calls.add("compression");
                    return memoryContext;
                },
                retrievalContext -> {
                    calls.add("dedupe");
                    return retrievalContext;
                },
                (request, memoryContext, retrievalContext) -> {
                    calls.add("assemble");
                    return new RuntimeContext(memoryContext, retrievalContext, Map.of(), Map.of(), Map.of(), Map.of(), List.of("summary", "doc1"));
                },
                runtimeContext -> {
                    calls.add("policy");
                    return runtimeContext;
                }
        );

        RuntimeContext context = pipeline.retrieve(new ContextRequest("e", "t", "u", "q", Map.of(), Map.of(), Map.of()));

        assertEquals(List.of("memory", "knowledge", "ranking", "compression", "dedupe", "assemble", "policy"), calls);
        assertEquals(2, context.assembledSegments().size());
    }
}