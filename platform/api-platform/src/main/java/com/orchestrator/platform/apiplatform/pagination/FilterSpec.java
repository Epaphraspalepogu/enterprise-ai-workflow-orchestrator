package com.orchestrator.platform.apiplatform.pagination;

import java.util.Map;
import java.util.Set;

public record FilterSpec(Map<String, String> equals, Set<String> tags, String query) {
    public FilterSpec {
        equals = equals == null ? Map.of() : Map.copyOf(equals);
        tags = tags == null ? Set.of() : Set.copyOf(tags);
    }
}