package com.orchestrator.platform.distributedexecution;

import com.orchestrator.platform.distributedexecution.monitoring.*;
import com.orchestrator.platform.distributedexecution.worker.WorkerHealth;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class ObservabilityContractsTest {

    @Test
    void shouldExposeAllTelemetryContracts() {
        WorkflowThroughputTelemetry throughput = new WorkflowThroughputTelemetry() {
            @Override
            public void recordWorkflowStarted() { }

            @Override
            public void recordWorkflowCompleted() { }
        };
        WorkerUtilizationTelemetry utilization = (workerId, value) -> { };
        ExecutionLatencyTelemetry latency = (executionId, value) -> { };
        QueueDepthTelemetry queueDepth = (queueName, depth) -> { };
        CheckpointFrequencyTelemetry checkpoint = executionId -> { };
        RecoveryTimeTelemetry recovery = (executionId, duration) -> { };
        SchedulingDelayTelemetry schedulingDelay = (scheduleId, delay) -> { };
        RetryRateTelemetry retryRate = (executionId, attempt) -> { };
        WorkerHealthTelemetry health = (workerId, state) -> { };
        BackpressureTelemetry backpressure = (queueName, depth, inFlight) -> { };

        assertDoesNotThrow(() -> {
            throughput.recordWorkflowStarted();
            throughput.recordWorkflowCompleted();
            utilization.recordUtilization("w1", 0.7);
            latency.recordLatency("exec-1", Duration.ofSeconds(2));
            queueDepth.recordDepth("q1", 100);
            checkpoint.recordCheckpoint("exec-1");
            recovery.recordRecovery("exec-1", Duration.ofMillis(600));
            schedulingDelay.recordDelay("sched-1", Duration.ofSeconds(5));
            retryRate.recordRetry("exec-1", 2);
            health.recordHealth("w1", WorkerHealth.HEALTHY);
            backpressure.recordBackpressure("q1", 200, 50);
        });
    }
}