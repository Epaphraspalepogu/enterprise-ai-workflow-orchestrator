package com.orchestrator.platform.distributedexecution.worker;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.NodeId;

import java.time.Instant;

public record WorkerAssignment(String workerId, ExecutionId executionId, NodeId nodeId, Instant assignedAt) {
}