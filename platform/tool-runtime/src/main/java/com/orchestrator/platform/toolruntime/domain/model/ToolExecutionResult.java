package com.orchestrator.platform.toolruntime.domain.model;

public record ToolExecutionResult(
        ToolState finalState,
        ToolResponse response,
        ToolStatistics statistics,
        String message,
        Throwable error
) {
    public static ToolExecutionResult success(ToolResponse response, ToolStatistics statistics) {
        return new ToolExecutionResult(ToolState.COMPLETED, response, statistics, "completed", null);
    }

    public static ToolExecutionResult failure(ToolState state, String message, Throwable error) {
        return new ToolExecutionResult(state,
                new ToolResponse(false, new com.orchestrator.platform.toolruntime.message.JsonResponsePayload(java.util.Map.of()), message, java.util.Map.of()),
                ToolStatistics.empty(),
                message,
                error);
    }
}