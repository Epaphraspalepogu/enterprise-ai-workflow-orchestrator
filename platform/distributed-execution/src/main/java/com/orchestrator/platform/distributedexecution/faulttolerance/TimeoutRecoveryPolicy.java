package com.orchestrator.platform.distributedexecution.faulttolerance;

import java.time.Duration;

public record TimeoutRecoveryPolicy(Duration nodeTimeout, Duration workflowTimeout) {
}