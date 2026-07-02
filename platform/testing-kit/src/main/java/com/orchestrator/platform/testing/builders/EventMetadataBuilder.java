package com.orchestrator.platform.testing.builders;

import com.orchestrator.platform.common.id.CorrelationId;
import com.orchestrator.platform.common.id.TraceId;
import com.orchestrator.platform.events.EventMetadata;

import java.time.Instant;

public final class EventMetadataBuilder {

    private String eventId = "evt_test";
    private String eventName = "test.event.created.v1";
    private Instant occurredAt = Instant.now();
    private String tenantId = "ten_test";
    private String workspaceId = "ws_test";
    private String projectId = "proj_test";
    private CorrelationId correlationId = new CorrelationId("corr_test");
    private TraceId traceId = new TraceId("trace_test");
    private String producer = "test-service";
    private int schemaVersion = 1;

    public EventMetadata build() {
        return new EventMetadata(
                eventId,
                eventName,
                occurredAt,
                tenantId,
                workspaceId,
                projectId,
                correlationId,
                traceId,
                producer,
                schemaVersion
        );
    }
}