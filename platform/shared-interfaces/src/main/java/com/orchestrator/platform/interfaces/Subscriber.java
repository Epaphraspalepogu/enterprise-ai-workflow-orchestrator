package com.orchestrator.platform.interfaces;

public interface Subscriber<T> {
    void onMessage(T message);
}