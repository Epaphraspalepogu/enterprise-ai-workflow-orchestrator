package com.orchestrator.platform.promptruntime.execution;

import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.promptruntime.domain.model.PromptContext;
import com.orchestrator.platform.promptruntime.domain.model.PromptVariables;

import java.util.Map;

public final class ExecutionContextMapper {
    public PromptContext toPromptContext(ExecutionContext context) {
        return new PromptContext(
                Map.of("tenantId", context.metadata().tenantId()),
                Map.of(),
                context.variables(),
                Map.of("userId", context.metadata().userId()),
                Map.of("traceId", context.metadata().traceId(), "correlationId", context.metadata().correlationId())
        );
    }

    public PromptVariables toPromptVariables(ExecutionContext context) {
        return new PromptVariables(context.variables());
    }
}