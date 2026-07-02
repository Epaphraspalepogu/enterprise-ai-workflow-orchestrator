package com.orchestrator.platform.executionengine.context;

public record ExecutionStatistics(
        int executedNodes,
        int retries,
        int failures,
        int waits
) {
    public static ExecutionStatistics initial() {
        return new ExecutionStatistics(0, 0, 0, 0);
    }

    public ExecutionStatistics incrementExecutedNodes() {
        return new ExecutionStatistics(executedNodes + 1, retries, failures, waits);
    }

    public ExecutionStatistics incrementRetries() {
        return new ExecutionStatistics(executedNodes, retries + 1, failures, waits);
    }

    public ExecutionStatistics incrementFailures() {
        return new ExecutionStatistics(executedNodes, retries, failures + 1, waits);
    }

    public ExecutionStatistics incrementWaits() {
        return new ExecutionStatistics(executedNodes, retries, failures, waits + 1);
    }
}