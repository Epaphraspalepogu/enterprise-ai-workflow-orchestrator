package com.orchestrator.platform.knowledgememoryruntime.runtime;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.SearchResult;
import com.orchestrator.platform.knowledgememoryruntime.retrieval.DeduplicationStage;

import java.util.LinkedHashMap;

public final class DefaultDeduplicationStage implements DeduplicationStage {
    @Override
    public RetrievalContext deduplicate(RetrievalContext retrievalContext) {
        LinkedHashMap<String, SearchResult> unique = new LinkedHashMap<>();
        for (SearchResult result : retrievalContext.results()) {
            unique.putIfAbsent(result.text(), result);
        }
        return new RetrievalContext(retrievalContext.query(), unique.values().stream().toList(), retrievalContext.filters());
    }
}