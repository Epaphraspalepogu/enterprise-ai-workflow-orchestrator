package com.orchestrator.platform.interfaces;

public interface Publisher<T> {
    void publish(T message);
}