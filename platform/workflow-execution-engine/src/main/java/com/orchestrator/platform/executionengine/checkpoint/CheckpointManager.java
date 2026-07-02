package com.orchestrator.platform.executionengine.checkpoint;

import com.orchestrator.platform.executionengine.context.ExecutionContext;

import java.util.Optional;

public interface CheckpointManager {
    ExecutionCheckpoint createCheckpoint(String executionId, ExecutionContext context);

    Optional<ExecutionCheckpoint> latestCheckpoint(String executionId);
}