package com.orchestrator.platform.executionengine.retry;

public record RetryResult(RetryDecision decision, RetryContext context) {
}