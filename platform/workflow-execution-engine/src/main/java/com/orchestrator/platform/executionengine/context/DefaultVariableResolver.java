package com.orchestrator.platform.executionengine.context;

public final class DefaultVariableResolver implements VariableResolver {
    @Override
    public Object resolve(String key, ExecutionContext context) {
        return context.variables().get(key);
    }
}