package com.orchestrator.platform.distributedexecution.messaging;

import java.time.Duration;

public interface RetryQueue {
    void scheduleRetry(Envelope<byte[]> envelope, Duration delay, int attempt);
}