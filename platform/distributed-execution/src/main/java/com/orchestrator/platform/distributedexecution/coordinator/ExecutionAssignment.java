package com.orchestrator.platform.distributedexecution.coordinator;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.NodeId;

import java.time.Instant;

public record ExecutionAssignment(ExecutionId executionId, NodeId nodeId, String workerId, String partitionId, Instant assignedAt) {
}