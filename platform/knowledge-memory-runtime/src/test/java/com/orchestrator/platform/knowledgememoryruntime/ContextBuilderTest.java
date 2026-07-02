package com.orchestrator.platform.knowledgememoryruntime;

import com.orchestrator.platform.knowledgememoryruntime.context.ContextRequest;
import com.orchestrator.platform.knowledgememoryruntime.context.DefaultContextBuilder;
import com.orchestrator.platform.knowledgememoryruntime.context.RuntimeContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.SearchResult;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.Metadata;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ContextBuilderTest {

    @Test
    void shouldBuildRuntimeContext() {
        DefaultContextBuilder builder = new DefaultContextBuilder();
        MemoryContext memoryContext = new MemoryContext(List.of(), Map.of("x", 1), "memory-summary");
        RetrievalContext retrievalContext = new RetrievalContext("query", List.of(new SearchResult("r1", "s1", "doc-text", 0.8d, new Metadata(Map.of()))), Map.of());

        RuntimeContext context = builder.build(new ContextRequest("e", "tenant", "user", "query", Map.of("workflow", true), Map.of("tool", true), Map.of("system", true)), memoryContext, retrievalContext);

        assertEquals(2, context.assembledSegments().size());
        assertEquals("tenant", context.userContext().get("tenantId"));
    }
}