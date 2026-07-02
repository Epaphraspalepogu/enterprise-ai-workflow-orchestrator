package com.orchestrator.platform.apiplatform.pagination;

import java.util.Set;

public record ProjectionSpec(Set<String> fields, Set<String> expand) {
    public ProjectionSpec {
        fields = fields == null ? Set.of() : Set.copyOf(fields);
        expand = expand == null ? Set.of() : Set.copyOf(expand);
    }
}