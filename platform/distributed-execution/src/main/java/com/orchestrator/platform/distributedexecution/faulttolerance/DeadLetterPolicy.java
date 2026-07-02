package com.orchestrator.platform.distributedexecution.faulttolerance;

public record DeadLetterPolicy(int maxDeliveryAttempts, boolean capturePayload) {
}