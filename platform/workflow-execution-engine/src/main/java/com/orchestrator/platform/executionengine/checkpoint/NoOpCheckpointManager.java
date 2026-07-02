package com.orchestrator.platform.executionengine.checkpoint;

import com.orchestrator.platform.executionengine.context.ExecutionContext;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

public final class NoOpCheckpointManager implements CheckpointManager {
    @Override
    public ExecutionCheckpoint createCheckpoint(String executionId, ExecutionContext context) {
        return new ExecutionCheckpoint(UUID.randomUUID().toString(), executionId, context, Instant.now());
    }

    @Override
    public Optional<ExecutionCheckpoint> latestCheckpoint(String executionId) {
        return Optional.empty();
    }
}