package com.orchestrator.platform.executionengine.context;

public interface VariableResolver {
    Object resolve(String key, ExecutionContext context);
}