package com.orchestrator.platform.distributedexecution.messaging;

public interface MessageSerializer<T> {
    byte[] serialize(T payload);
}