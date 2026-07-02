package com.orchestrator.platform.executionengine.retry;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RetryCoordinatorTest {

    private final RetryCoordinator coordinator = new RetryCoordinator();

    @Test
    void shouldReturnRetryDecisionWhenAttemptsRemain() {
        RetryPolicy policy = new RetryPolicy(3, Duration.ofMillis(100), RetryStrategyType.EXPONENTIAL);
        RetryContext context = new RetryContext(0, List.of(), new RuntimeException("x"));

        RetryResult result = coordinator.evaluate(policy, context);

        assertEquals(RetryDecisionType.RETRY, result.decision().decisionType());
        assertEquals(Duration.ofMillis(100), result.decision().nextDelay());
        assertEquals(1, result.context().attempt());
    }

    @Test
    void shouldFailWhenAttemptsReached() {
        RetryPolicy policy = new RetryPolicy(1, Duration.ofMillis(100), RetryStrategyType.FIXED);
        RetryContext context = new RetryContext(1, List.of(), new RuntimeException("x"));

        RetryResult result = coordinator.evaluate(policy, context);

        assertEquals(RetryDecisionType.FAIL, result.decision().decisionType());
    }
}