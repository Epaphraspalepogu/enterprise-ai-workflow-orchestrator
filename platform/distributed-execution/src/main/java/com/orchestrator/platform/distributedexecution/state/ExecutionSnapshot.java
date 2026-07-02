package com.orchestrator.platform.distributedexecution.state;

public record ExecutionSnapshot(ExecutionMetadata metadata, ExecutionState state, ExecutionContext context) {
}