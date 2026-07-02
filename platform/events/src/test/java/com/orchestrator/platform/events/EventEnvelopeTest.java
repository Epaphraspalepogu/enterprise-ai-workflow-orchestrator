package com.orchestrator.platform.events;

import com.orchestrator.platform.common.id.CorrelationId;
import com.orchestrator.platform.common.id.TraceId;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EventEnvelopeTest {

    @Test
    void shouldHoldMetadataAndPayload() {
        EventMetadata metadata = new EventMetadata(
                "evt_1",
                "execution.lifecycle.started.v1",
                Instant.now(),
                "ten_1",
                "ws_1",
                "proj_1",
                new CorrelationId("corr_1"),
                new TraceId("trace_1"),
                "workflow-service",
                1
        );
        EventEnvelope<String> envelope = new EventEnvelope<>(metadata, "payload");

        assertEquals("payload", envelope.payload());
        assertEquals("evt_1", envelope.metadata().eventId());
    }
}