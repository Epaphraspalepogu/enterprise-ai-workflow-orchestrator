package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.util.List;
import java.util.Map;

public record RetrievalContext(String query, List<SearchResult> results, Map<String, Object> filters) {
    public RetrievalContext {
        results = results == null ? List.of() : List.copyOf(results);
        filters = filters == null ? Map.of() : Map.copyOf(filters);
    }
}