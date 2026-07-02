package com.orchestrator.platform.distributedexecution;

import com.orchestrator.platform.distributedexecution.worker.*;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class WorkerFrameworkTest {

    @Test
    void shouldCoverWorkerLifecycleHealthAndRecovery() {
        Worker worker = new Worker() {
            @Override
            public WorkerSession startSession(WorkerRegistration registration) {
                return new WorkerSession("session-1", registration.workerId(), Instant.now(), WorkerLifecycle.RUNNING);
            }

            @Override
            public void stopSession(WorkerSession session) {
            }

            @Override
            public WorkerHealth health(WorkerSession session) {
                return WorkerHealth.HEALTHY;
            }
        };
        WorkerPool pool = new InMemoryWorkerPool();
        WorkerRecovery recovery = (failure, registration) -> new WorkerSession("session-recovered", registration.workerId(), Instant.now(), WorkerLifecycle.RUNNING);

        WorkerRegistration registration = new WorkerRegistration(
                "worker-1",
                new WorkerMetadata("worker-1", "localhost", Set.of(new WorkerCapability("delay", 5, Map.of())), Map.of()),
                Instant.now());
        pool.register(registration);
        WorkerSession session = worker.startSession(registration);
        WorkerFailure failure = new WorkerFailure("worker-1", "heartbeat timeout", true, Instant.now());
        WorkerSession recovered = recovery.recover(failure, registration);

        assertEquals(WorkerHealth.HEALTHY, worker.health(session));
        assertEquals("worker-1", recovered.workerId());
        assertEquals(1, pool.availableWorkers().size());
    }

    private static final class InMemoryWorkerPool implements WorkerPool {
        private final Map<String, WorkerMetadata> workers = new HashMap<>();

        @Override
        public void register(WorkerRegistration registration) {
            workers.put(registration.workerId(), registration.metadata());
        }

        @Override
        public void unregister(String workerId) {
            workers.remove(workerId);
        }

        @Override
        public Optional<WorkerMetadata> findById(String workerId) {
            return Optional.ofNullable(workers.get(workerId));
        }

        @Override
        public List<WorkerMetadata> availableWorkers() {
            return workers.values().stream().toList();
        }
    }
}