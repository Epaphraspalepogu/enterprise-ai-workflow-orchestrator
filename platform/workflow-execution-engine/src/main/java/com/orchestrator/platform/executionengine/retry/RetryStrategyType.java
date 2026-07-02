package com.orchestrator.platform.executionengine.retry;

public enum RetryStrategyType {
    EXPONENTIAL,
    LINEAR,
    FIXED,
    NONE
}