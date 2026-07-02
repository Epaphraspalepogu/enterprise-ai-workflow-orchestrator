package com.orchestrator.platform.agentruntime.domain.model;

public record AgentExecutionResult(
        AgentState finalState,
        AgentOutput output,
        AgentStatistics statistics,
        String message,
        Throwable error
) {
    public static AgentExecutionResult success(AgentOutput output, AgentStatistics statistics) {
        return new AgentExecutionResult(AgentState.COMPLETED, output, statistics, "completed", null);
    }

    public static AgentExecutionResult failure(AgentState state, String message, Throwable error) {
        return new AgentExecutionResult(state, new AgentOutput(java.util.Map.of(), "", 0.0d), AgentStatistics.empty(), message, error);
    }
}