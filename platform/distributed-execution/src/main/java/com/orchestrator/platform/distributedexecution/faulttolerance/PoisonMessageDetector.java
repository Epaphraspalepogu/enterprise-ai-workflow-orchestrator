package com.orchestrator.platform.distributedexecution.faulttolerance;

import com.orchestrator.platform.distributedexecution.messaging.Envelope;

public interface PoisonMessageDetector {
    boolean isPoisonMessage(Envelope<byte[]> envelope, int attempts);
}