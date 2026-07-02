package com.orchestrator.platform.apiplatform.graphql;

import java.util.Map;

public record GraphQLQuery(String name, String query, Map<String, Object> variables) {
    public GraphQLQuery {
        variables = variables == null ? Map.of() : Map.copyOf(variables);
    }
}