package com.orchestrator.platform.executionengine.checkpoint;

import com.orchestrator.platform.executionengine.context.ExecutionContext;

import java.time.Instant;

public record ExecutionCheckpoint(String checkpointId, String executionId, ExecutionContext context, Instant createdAt) {
}