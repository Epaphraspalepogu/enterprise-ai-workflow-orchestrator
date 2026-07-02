package com.orchestrator.platform.knowledgememoryruntime;

import com.orchestrator.platform.knowledgememoryruntime.context.ContextRequest;
import com.orchestrator.platform.knowledgememoryruntime.context.RuntimeContext;
import com.orchestrator.platform.knowledgememoryruntime.retrieval.RetrievalPipeline;
import com.orchestrator.platform.knowledgememoryruntime.runtime.DefaultKnowledgeMemoryRuntime;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RuntimeIntegrationTest {

    @Test
    void shouldDelegateRuntimeToRetrievalPipeline() {
        RetrievalPipeline pipeline = request -> new RuntimeContext(null, null, Map.of(), Map.of(), Map.of(), Map.of(), List.of("a", "b"));
        DefaultKnowledgeMemoryRuntime runtime = new DefaultKnowledgeMemoryRuntime(pipeline);

        RuntimeContext context = runtime.buildContext(new ContextRequest("e", "t", "u", "q", Map.of(), Map.of(), Map.of()));

        assertEquals(2, context.assembledSegments().size());
    }
}