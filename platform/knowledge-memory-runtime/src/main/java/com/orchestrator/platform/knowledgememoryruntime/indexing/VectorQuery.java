package com.orchestrator.platform.knowledgememoryruntime.indexing;

import java.util.List;
import java.util.Map;

public record VectorQuery(List<Double> vector, int limit, Map<String, Object> filters) {
    public VectorQuery {
        vector = vector == null ? List.of() : List.copyOf(vector);
        filters = filters == null ? Map.of() : Map.copyOf(filters);
    }
}