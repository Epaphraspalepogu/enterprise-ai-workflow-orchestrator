package com.orchestrator.platform.executionengine.policy;

import com.orchestrator.platform.executionengine.retry.RetryPolicy;
import com.orchestrator.platform.executionengine.timeout.TimeoutPolicy;

public record EngineExecutionPolicy(RetryPolicy retryPolicy, TimeoutPolicy timeoutPolicy, int maxSteps) {
    public EngineExecutionPolicy {
        if (retryPolicy == null || timeoutPolicy == null) {
            throw new IllegalArgumentException("retryPolicy and timeoutPolicy must be provided");
        }
        if (maxSteps < 1) {
            throw new IllegalArgumentException("maxSteps must be at least 1");
        }
    }
}