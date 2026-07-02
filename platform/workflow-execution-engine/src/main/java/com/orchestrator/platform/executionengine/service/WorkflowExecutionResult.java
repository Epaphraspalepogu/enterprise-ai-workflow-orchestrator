package com.orchestrator.platform.executionengine.service;

import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.state.ExecutionEngineState;

public record WorkflowExecutionResult(ExecutionEngineState state, ExecutionContext context, String message) {
}