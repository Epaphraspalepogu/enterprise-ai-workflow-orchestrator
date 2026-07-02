package com.orchestrator.platform.distributedexecution.messaging;

public interface Subscriber<T> {
    void onMessage(java.util.function.Consumer<Envelope<T>> handler);

    void acknowledge(Offset offset);

    void negativeAcknowledge(Offset offset, String reason);
}