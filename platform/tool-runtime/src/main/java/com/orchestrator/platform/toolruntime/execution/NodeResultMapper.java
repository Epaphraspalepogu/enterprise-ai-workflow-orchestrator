package com.orchestrator.platform.toolruntime.execution;

import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import com.orchestrator.platform.toolruntime.domain.model.ToolExecutionResult;
import com.orchestrator.platform.toolruntime.domain.model.ToolState;
import com.orchestrator.platform.toolruntime.message.JsonResponsePayload;

import java.util.HashMap;
import java.util.Map;

public final class NodeResultMapper {
    public NodeExecutionResult map(ToolExecutionResult result) {
        if (result.finalState() == ToolState.COMPLETED && result.response().payload() instanceof JsonResponsePayload json) {
            return NodeExecutionResult.success(json.body());
        }
        if (result.finalState() == ToolState.WAITING) {
            return NodeExecutionResult.waiting(result.message());
        }
        Map<String, Object> error = new HashMap<>();
        error.put("message", result.message());
        return NodeExecutionResult.failure(result.message(), result.error());
    }
}