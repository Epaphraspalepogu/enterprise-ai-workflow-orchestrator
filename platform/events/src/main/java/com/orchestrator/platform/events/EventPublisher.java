package com.orchestrator.platform.events;

public interface EventPublisher {
    <T> void publish(EventEnvelope<T> eventEnvelope);
}