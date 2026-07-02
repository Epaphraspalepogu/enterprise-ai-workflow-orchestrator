package com.orchestrator.platform.distributedexecution.state;

import java.util.Map;

public record ExecutionContext(Map<String, Object> variables, Map<String, Object> runtimeState) {
    public ExecutionContext {
        variables = variables == null ? Map.of() : Map.copyOf(variables);
        runtimeState = runtimeState == null ? Map.of() : Map.copyOf(runtimeState);
    }
}