package com.orchestrator.platform.knowledgememoryruntime.context;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;

import java.util.List;
import java.util.Map;

public record RuntimeContext(
        MemoryContext memoryContext,
        RetrievalContext retrievalContext,
        Map<String, Object> toolContext,
        Map<String, Object> workflowContext,
        Map<String, Object> userContext,
        Map<String, Object> systemContext,
        List<String> assembledSegments
) {
    public RuntimeContext {
        toolContext = toolContext == null ? Map.of() : Map.copyOf(toolContext);
        workflowContext = workflowContext == null ? Map.of() : Map.copyOf(workflowContext);
        userContext = userContext == null ? Map.of() : Map.copyOf(userContext);
        systemContext = systemContext == null ? Map.of() : Map.copyOf(systemContext);
        assembledSegments = assembledSegments == null ? List.of() : List.copyOf(assembledSegments);
    }
}