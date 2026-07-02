package com.orchestrator.platform.distributedexecution.worker;

public interface WorkerRecovery {
    WorkerSession recover(WorkerFailure failure, WorkerRegistration registration);
}