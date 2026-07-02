package com.orchestrator.platform.executionengine.retry;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

public final class RetryCoordinator {

    public RetryResult evaluate(RetryPolicy policy, RetryContext context) {
        if (context.attempt() >= policy.maxAttempts()) {
            RetryDecision decision = new RetryDecision(RetryDecisionType.FAIL, Duration.ZERO, "max attempts reached");
            return new RetryResult(decision, context);
        }

        RetryStrategy strategy = switch (policy.strategyType()) {
            case EXPONENTIAL -> new ExponentialBackoffRetryStrategy();
            case LINEAR -> new LinearRetryStrategy();
            case FIXED -> new FixedRetryStrategy();
            case NONE -> new NoRetryStrategy();
        };

        int nextAttempt = context.attempt() + 1;
        Duration delay = strategy.calculateDelay(nextAttempt, policy);
        RetryDecision decision = new RetryDecision(RetryDecisionType.RETRY, delay, "retryable");

        ArrayList<RetryHistoryEntry> history = new ArrayList<>(context.history());
        history.add(new RetryHistoryEntry(nextAttempt, delay, Instant.now(), "scheduled"));
        RetryContext next = new RetryContext(nextAttempt, history, context.lastError());
        return new RetryResult(decision, next);
    }
}