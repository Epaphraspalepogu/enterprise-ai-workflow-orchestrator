package com.orchestrator.platform.distributedexecution.checkpoint;

public record ExecutionSnapshot(CheckpointMetadata metadata, StateSnapshot state) implements Snapshot {
}