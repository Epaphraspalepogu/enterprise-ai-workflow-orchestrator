package com.orchestrator.platform.promptruntime.execution;

import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import com.orchestrator.platform.promptruntime.domain.model.PromptOutput;

import java.util.Map;

public final class NodeResultMapper {
    public NodeExecutionResult map(PromptOutput output) {
        return NodeExecutionResult.success(Map.of(
                "renderedPrompt", output.renderedPrompt(),
                "estimatedTokens", output.estimatedTokens()));
    }
}