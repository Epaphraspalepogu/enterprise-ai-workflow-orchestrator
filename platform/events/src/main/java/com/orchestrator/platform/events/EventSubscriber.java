package com.orchestrator.platform.events;

public interface EventSubscriber<T> {
    void onEvent(EventEnvelope<T> eventEnvelope);
}