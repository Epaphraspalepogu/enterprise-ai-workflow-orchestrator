package com.orchestrator.platform.distributedexecution.faulttolerance;

public record BackpressurePolicy(int maxQueueDepth, int maxInFlight, double highWatermark) {
}