package com.orchestrator.platform.distributedexecution.faulttolerance;

import java.time.Duration;

public record RetryPolicy(int maxAttempts, Duration initialDelay, double multiplier) {
}