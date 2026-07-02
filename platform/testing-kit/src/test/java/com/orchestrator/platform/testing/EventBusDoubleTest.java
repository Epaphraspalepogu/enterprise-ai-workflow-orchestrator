package com.orchestrator.platform.testing;

import com.orchestrator.platform.events.EventEnvelope;
import com.orchestrator.platform.testing.builders.EventMetadataBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EventBusDoubleTest {

    @Test
    void shouldCapturePublishedEvents() {
        EventBusDouble eventBusDouble = new EventBusDouble();
        eventBusDouble.publish(new EventEnvelope<>(new EventMetadataBuilder().build(), "payload"));

        assertEquals(1, eventBusDouble.capturedEvents().size());
    }
}