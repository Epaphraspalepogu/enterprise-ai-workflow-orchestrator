package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.util.Set;

public record Categories(Set<String> values) {
    public Categories {
        values = values == null ? Set.of() : Set.copyOf(values);
    }
}