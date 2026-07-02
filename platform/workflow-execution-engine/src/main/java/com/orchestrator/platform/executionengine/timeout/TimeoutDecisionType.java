package com.orchestrator.platform.executionengine.timeout;

public enum TimeoutDecisionType {
    CONTINUE,
    NODE_TIMED_OUT,
    EXECUTION_TIMED_OUT,
    GLOBAL_TIMED_OUT
}