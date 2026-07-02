package com.orchestrator.platform.distributedexecution.worker;

public interface Worker {
    WorkerSession startSession(WorkerRegistration registration);

    void stopSession(WorkerSession session);

    WorkerHealth health(WorkerSession session);
}