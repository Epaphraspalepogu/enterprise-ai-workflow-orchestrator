package com.orchestrator.platform.knowledgememoryruntime.indexing;

import java.util.Map;

public record VectorResult(String id, double score, Map<String, Object> payload) {
    public VectorResult {
        payload = payload == null ? Map.of() : Map.copyOf(payload);
    }
}