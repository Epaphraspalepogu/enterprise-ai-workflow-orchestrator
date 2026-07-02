package com.orchestrator.platform.workflowdefinition.dto;

import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersionStatus;

import java.time.Instant;

public record VersionDetailsDto(Version version, WorkflowVersionStatus status, Instant createdAt, int nodeCount,
                                int edgeCount) {
}