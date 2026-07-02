package com.orchestrator.platform.distributedexecution.checkpoint;

public record Checkpoint(CheckpointMetadata metadata, ExecutionSnapshot snapshot, ResumeToken resumeToken) {
}