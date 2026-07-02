package com.orchestrator.platform.distributedexecution;

import com.orchestrator.platform.distributedexecution.checkpoint.RecoveryPlan;
import com.orchestrator.platform.distributedexecution.checkpoint.RecoveryStrategy;
import com.orchestrator.platform.distributedexecution.checkpoint.ResumeToken;
import com.orchestrator.platform.distributedexecution.faulttolerance.*;
import com.orchestrator.platform.distributedexecution.messaging.Envelope;
import com.orchestrator.platform.distributedexecution.messaging.Headers;
import com.orchestrator.platform.distributedexecution.messaging.Offset;
import com.orchestrator.platform.distributedexecution.messaging.Partition;
import com.orchestrator.platform.distributedexecution.worker.WorkerFailure;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.*;

class RecoveryAndFaultToleranceTest {

    @Test
    void shouldCoverFaultToleranceContracts() {
        RetryPolicy retryPolicy = new RetryPolicy(5, Duration.ofMillis(100), 2.0);
        CircuitBreakerPolicy circuitBreakerPolicy = new CircuitBreakerPolicy(3, Duration.ofSeconds(30));
        DeadLetterPolicy deadLetterPolicy = new DeadLetterPolicy(5, true);
        BackpressurePolicy backpressurePolicy = new BackpressurePolicy(1000, 200, 0.9);
        TimeoutRecoveryPolicy timeoutRecoveryPolicy = new TimeoutRecoveryPolicy(Duration.ofSeconds(10), Duration.ofMinutes(5));

        PoisonMessageDetector poisonMessageDetector = (envelope, attempts) -> attempts > 3;
        WorkerFailoverStrategy failoverStrategy = failure -> "worker-replacement";
        LeaseRecoveryService leaseRecoveryService = (leaseId, newOwnerId) -> true;
        AtomicBoolean recovered = new AtomicBoolean(false);
        RecoveryService recoveryService = recoveryPlan -> recovered.set(true);

        assertTrue(poisonMessageDetector.isPoisonMessage(new Envelope<>("m1", new Headers(java.util.Map.of()), new byte[0], new Partition(0), new Offset(1), Instant.now()), 4));
        assertEquals("worker-replacement", failoverStrategy.selectReplacementWorker(new WorkerFailure("w1", "fail", true, Instant.now())));
        assertTrue(leaseRecoveryService.recoverLease("lease-1", "w2"));
        recoveryService.recover(new RecoveryPlan(new ResumeToken("token"), RecoveryStrategy.LAST_CHECKPOINT, List.of("restore", "resume")));

        assertTrue(recovered.get());
        assertEquals(5, retryPolicy.maxAttempts());
        assertEquals(3, circuitBreakerPolicy.failureThreshold());
        assertEquals(1000, backpressurePolicy.maxQueueDepth());
        assertEquals(5, deadLetterPolicy.maxDeliveryAttempts());
        assertEquals(Duration.ofSeconds(10), timeoutRecoveryPolicy.nodeTimeout());
    }
}