package com.orchestrator.platform.distributedexecution.messaging;

public interface Publisher<T> {
    void publish(Envelope<T> envelope);
}