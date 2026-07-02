package com.orchestrator.platform.distributedexecution.worker;

import java.util.List;
import java.util.Optional;

public interface WorkerPool {
    void register(WorkerRegistration registration);

    void unregister(String workerId);

    Optional<WorkerMetadata> findById(String workerId);

    List<WorkerMetadata> availableWorkers();
}