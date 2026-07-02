package com.orchestrator.platform.apiplatform.integration;

import com.orchestrator.platform.distributedexecution.coordinator.ExecutionCoordinator;
import com.orchestrator.platform.distributedexecution.scheduler.Scheduler;

public interface DistributedExecutionGateway {
    ExecutionCoordinator executionCoordinator();

    Scheduler scheduler();
}