package com.orchestrator.platform.distributedexecution;

import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.distributedexecution.checkpoint.*;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class CheckpointLifecycleTest {

    @Test
    void shouldCreateStoreAndRestoreCheckpoint() {
        CheckpointStore store = new InMemoryCheckpointStore();
        CheckpointMetadata metadata = new CheckpointMetadata("cp-1", new ExecutionId("exec-1"), "node-1", Instant.now(), Map.of());
        Checkpoint checkpoint = new Checkpoint(metadata, new ExecutionSnapshot(metadata, new StateSnapshot(Map.of("x", 1))), new ResumeToken("resume-1"));

        store.save(checkpoint);
        Optional<Checkpoint> loaded = store.latest(new ExecutionId("exec-1"));

        assertTrue(loaded.isPresent());
        assertEquals("resume-1", loaded.orElseThrow().resumeToken().value());
        assertEquals(1, loaded.orElseThrow().snapshot().state().values().get("x"));
    }

    private static final class InMemoryCheckpointStore implements CheckpointStore {
        private final Map<String, Checkpoint> checkpoints = new HashMap<>();

        @Override
        public Checkpoint save(Checkpoint checkpoint) {
            checkpoints.put(checkpoint.metadata().checkpointId(), checkpoint);
            return checkpoint;
        }

        @Override
        public Optional<Checkpoint> latest(ExecutionId executionId) {
            return checkpoints.values().stream().filter(value -> value.metadata().executionId().equals(executionId)).findFirst();
        }

        @Override
        public Optional<Checkpoint> find(String checkpointId) {
            return Optional.ofNullable(checkpoints.get(checkpointId));
        }

        @Override
        public void delete(String checkpointId) {
            checkpoints.remove(checkpointId);
        }
    }
}