package com.orchestrator.platform.events;

public interface EventSerializer {
    <T> byte[] serialize(EventEnvelope<T> eventEnvelope);

    <T> EventEnvelope<T> deserialize(byte[] payload, Class<T> payloadClass);
}