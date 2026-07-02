package com.orchestrator.platform.distributedexecution.checkpoint;

public interface Snapshot {
    CheckpointMetadata metadata();

    StateSnapshot state();
}