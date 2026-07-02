package com.orchestrator.platform.distributedexecution.state;

public enum ExecutionState {
    PLANNED,
    DISPATCHED,
    RUNNING,
    PAUSED,
    COMPLETED,
    FAILED,
    CANCELLED,
    RECOVERING
}