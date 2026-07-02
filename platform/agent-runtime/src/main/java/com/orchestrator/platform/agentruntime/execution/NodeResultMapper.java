package com.orchestrator.platform.agentruntime.execution;

import com.orchestrator.platform.agentruntime.domain.model.AgentExecutionResult;
import com.orchestrator.platform.agentruntime.domain.model.AgentState;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;

import java.util.HashMap;

public final class NodeResultMapper {

    public NodeExecutionResult toNodeResult(AgentExecutionResult result) {
        if (result.finalState() == AgentState.COMPLETED) {
            return NodeExecutionResult.success(result.output().payload());
        }
        if (result.finalState() == AgentState.WAITING) {
            return NodeExecutionResult.waiting(result.message());
        }
        HashMap<String, Object> payload = new HashMap<>();
        payload.put("error", result.message());
        return NodeExecutionResult.failure(result.message(), result.error());
    }
}