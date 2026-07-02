package com.orchestrator.platform.executionengine.retry;

import java.time.Duration;

public record RetryDecision(RetryDecisionType decisionType, Duration nextDelay, String reason) {
}