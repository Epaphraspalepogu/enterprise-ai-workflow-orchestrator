package com.orchestrator.platform.knowledgememoryruntime.providers;

import java.util.Map;

public record RetrievalQuery(String query, Map<String, Object> filters) {
    public RetrievalQuery {
        filters = filters == null ? Map.of() : Map.copyOf(filters);
    }
}