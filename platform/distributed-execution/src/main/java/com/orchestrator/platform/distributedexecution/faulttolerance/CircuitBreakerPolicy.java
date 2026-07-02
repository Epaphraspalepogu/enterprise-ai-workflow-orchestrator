package com.orchestrator.platform.distributedexecution.faulttolerance;

import java.time.Duration;

public record CircuitBreakerPolicy(int failureThreshold, Duration openDuration) {
}