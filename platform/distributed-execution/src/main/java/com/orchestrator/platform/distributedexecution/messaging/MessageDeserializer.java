package com.orchestrator.platform.distributedexecution.messaging;

public interface MessageDeserializer<T> {
    T deserialize(byte[] payload);
}