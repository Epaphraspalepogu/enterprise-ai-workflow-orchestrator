package com.orchestrator.platform.executionengine.context;

import java.time.Instant;
import java.util.Map;

public final class DefaultContextManager implements ContextManager {
    @Override
    public ExecutionContext initialize(ExecutionMetadata metadata, Map<String, Object> variables, Instant startedAt) {
        return ExecutionContext.initialize(metadata, variables, startedAt);
    }

    @Override
    public ExecutionContext snapshot(ExecutionContext context) {
        return context;
    }
}