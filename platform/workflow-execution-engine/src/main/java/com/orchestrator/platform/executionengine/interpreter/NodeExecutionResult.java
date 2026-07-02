package com.orchestrator.platform.executionengine.interpreter;

import java.util.Map;

public record NodeExecutionResult(
        NodeExecutionStatus status,
        Map<String, Object> outputVariables,
        String message,
        Throwable error
) {
    public NodeExecutionResult {
        if (status == null) {
            throw new IllegalArgumentException("status must not be null");
        }
        outputVariables = outputVariables == null ? Map.of() : Map.copyOf(outputVariables);
    }

    public static NodeExecutionResult success(Map<String, Object> outputVariables) {
        return new NodeExecutionResult(NodeExecutionStatus.SUCCESS, outputVariables, "success", null);
    }

    public static NodeExecutionResult waiting(String message) {
        return new NodeExecutionResult(NodeExecutionStatus.WAITING, Map.of(), message, null);
    }

    public static NodeExecutionResult failure(String message, Throwable error) {
        return new NodeExecutionResult(NodeExecutionStatus.FAILED, Map.of(), message, error);
    }
}