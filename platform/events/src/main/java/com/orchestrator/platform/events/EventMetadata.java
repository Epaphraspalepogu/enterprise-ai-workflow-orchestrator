package com.orchestrator.platform.events;

import com.orchestrator.platform.common.id.CorrelationId;
import com.orchestrator.platform.common.id.TraceId;

import java.time.Instant;

public record EventMetadata(
        String eventId,
        String eventName,
        Instant occurredAt,
        String tenantId,
        String workspaceId,
        String projectId,
        CorrelationId correlationId,
        TraceId traceId,
        String producer,
        int schemaVersion
) {
}