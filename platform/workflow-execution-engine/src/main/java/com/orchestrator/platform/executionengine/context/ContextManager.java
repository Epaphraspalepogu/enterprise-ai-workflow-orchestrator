package com.orchestrator.platform.executionengine.context;

public interface ContextManager {
    ExecutionContext initialize(ExecutionMetadata metadata, java.util.Map<String, Object> variables, java.time.Instant startedAt);

    ExecutionContext snapshot(ExecutionContext context);
}