package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.util.Map;

public record Metadata(Map<String, Object> values) {
    public Metadata {
        values = values == null ? Map.of() : Map.copyOf(values);
    }
}