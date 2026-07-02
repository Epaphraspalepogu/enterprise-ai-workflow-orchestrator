package com.orchestrator.platform.distributedexecution.checkpoint;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;

import java.util.Optional;

public interface CheckpointStore {
    Checkpoint save(Checkpoint checkpoint);

    Optional<Checkpoint> latest(ExecutionId executionId);

    Optional<Checkpoint> find(String checkpointId);

    void delete(String checkpointId);
}