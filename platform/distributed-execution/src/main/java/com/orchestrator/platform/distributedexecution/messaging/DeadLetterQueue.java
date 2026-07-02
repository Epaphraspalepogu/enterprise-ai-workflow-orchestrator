package com.orchestrator.platform.distributedexecution.messaging;

public interface DeadLetterQueue {
    void send(Envelope<byte[]> envelope, String reason);
}