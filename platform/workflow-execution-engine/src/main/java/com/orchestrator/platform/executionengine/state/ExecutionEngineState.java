package com.orchestrator.platform.executionengine.state;

public enum ExecutionEngineState {
    CREATED,
    VALIDATING,
    READY,
    RUNNING,
    WAITING,
    PAUSED,
    RETRYING,
    FAILED,
    CANCELLED,
    TIMED_OUT,
    COMPLETED,
    COMPENSATING,
    ROLLED_BACK
}