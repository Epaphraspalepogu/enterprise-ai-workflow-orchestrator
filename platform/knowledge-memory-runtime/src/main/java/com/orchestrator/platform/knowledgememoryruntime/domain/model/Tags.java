package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.util.Set;

public record Tags(Set<String> values) {
    public Tags {
        values = values == null ? Set.of() : Set.copyOf(values);
    }
}