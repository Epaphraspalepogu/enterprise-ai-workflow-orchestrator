package com.orchestrator.platform.knowledgememoryruntime.execution;

import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import com.orchestrator.platform.knowledgememoryruntime.context.RuntimeContext;

import java.util.Map;

public final class NodeResultMapper {
    public NodeExecutionResult map(RuntimeContext runtimeContext) {
        String memorySummary = runtimeContext.memoryContext() == null
            ? ""
            : runtimeContext.memoryContext().summary();
        int retrievalCount = runtimeContext.retrievalContext() == null
            ? 0
            : runtimeContext.retrievalContext().results().size();

        return NodeExecutionResult.success(Map.of(
                "contextSegments", runtimeContext.assembledSegments(),
            "memorySummary", memorySummary,
            "retrievalCount", retrievalCount
        ));
    }
}