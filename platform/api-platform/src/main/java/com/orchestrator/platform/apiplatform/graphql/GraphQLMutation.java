package com.orchestrator.platform.apiplatform.graphql;

import java.util.Map;

public record GraphQLMutation(String name, String mutation, Map<String, Object> variables) {
    public GraphQLMutation {
        variables = variables == null ? Map.of() : Map.copyOf(variables);
    }
}