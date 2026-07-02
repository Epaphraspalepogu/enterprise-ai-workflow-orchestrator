package com.orchestrator.platform.executionengine.timeout;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TimeoutManagerTest {

    private final TimeoutManager timeoutManager = new TimeoutManager();

    @Test
    void shouldContinueWhenWithinThresholds() {
        TimeoutPolicy policy = new TimeoutPolicy(Duration.ofMinutes(2), Duration.ofMinutes(10), Duration.ofMinutes(15));
        Instant now = Instant.now();

        TimeoutDecision decision = timeoutManager.evaluate(policy, new ExecutionTimeoutContext(now.minusSeconds(30), now.minusSeconds(10), now));

        assertEquals(TimeoutDecisionType.CONTINUE, decision.decisionType());
    }

    @Test
    void shouldTimeOutNodeWhenNodeThresholdExceeded() {
        TimeoutPolicy policy = new TimeoutPolicy(Duration.ofSeconds(5), Duration.ofMinutes(10), Duration.ofMinutes(15));
        Instant now = Instant.now();

        TimeoutDecision decision = timeoutManager.evaluate(policy, new ExecutionTimeoutContext(now.minusSeconds(30), now.minusSeconds(6), now));

        assertEquals(TimeoutDecisionType.NODE_TIMED_OUT, decision.decisionType());
    }
}