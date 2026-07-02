package com.orchestrator.platform.testing;

import com.orchestrator.platform.events.EventEnvelope;
import com.orchestrator.platform.events.EventPublisher;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class EventBusDouble implements EventPublisher {

    private final List<EventEnvelope<?>> captured = new ArrayList<>();

    @Override
    public <T> void publish(EventEnvelope<T> eventEnvelope) {
        captured.add(eventEnvelope);
    }

    public List<EventEnvelope<?>> capturedEvents() {
        return Collections.unmodifiableList(captured);
    }
}