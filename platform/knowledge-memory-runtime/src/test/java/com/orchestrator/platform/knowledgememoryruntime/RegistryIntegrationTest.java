package com.orchestrator.platform.knowledgememoryruntime;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.Metadata;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.SearchResult;
import com.orchestrator.platform.knowledgememoryruntime.integration.registry.RegistryAwareKnowledgeProvider;
import com.orchestrator.platform.knowledgememoryruntime.providers.KnowledgeProvider;
import com.orchestrator.platform.knowledgememoryruntime.providers.RetrievalQuery;
import com.orchestrator.platform.registry.domain.RegistryCategory;
import com.orchestrator.platform.registry.domain.RegistryReference;
import com.orchestrator.platform.registry.integration.knowledge.KnowledgeRuntimeAssetResolver;
import com.orchestrator.platform.coredomain.valueobject.Version;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RegistryIntegrationTest {

    @Test
    void shouldResolveKnowledgeAssetsBeforeDelegatingRetrieval() {
        KnowledgeProvider delegate = query -> new RetrievalContext(query.query(), List.of(new SearchResult("r1", "doc-1", "text", 0.8, new Metadata(Map.of()))), query.filters());
        KnowledgeRuntimeAssetResolver resolver = (query, limit) -> List.of(new RegistryReference("knowledge-1", RegistryCategory.KNOWLEDGE, new Version(1, 0, 0), "org", "ws"));

        RegistryAwareKnowledgeProvider provider = new RegistryAwareKnowledgeProvider(delegate, resolver);
        RetrievalContext context = provider.retrieve(new RetrievalQuery("enterprise policy", Map.of("workspace", "ws")));

        assertEquals("enterprise policy", context.query());
        assertEquals(1, context.results().size());
    }
}