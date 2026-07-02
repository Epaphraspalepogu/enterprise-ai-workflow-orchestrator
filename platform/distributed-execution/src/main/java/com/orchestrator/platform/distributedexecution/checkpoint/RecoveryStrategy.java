package com.orchestrator.platform.distributedexecution.checkpoint;

public enum RecoveryStrategy {
    LAST_CHECKPOINT,
    FULL_REPLAY,
    PARTIAL_REPLAY,
    COMPENSATING_ACTION
}