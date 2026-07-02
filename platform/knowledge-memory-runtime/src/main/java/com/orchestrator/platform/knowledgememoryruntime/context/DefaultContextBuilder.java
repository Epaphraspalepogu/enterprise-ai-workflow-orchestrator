package com.orchestrator.platform.knowledgememoryruntime.context;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultContextBuilder implements ContextBuilder {
    @Override
    public RuntimeContext build(ContextRequest request, MemoryContext memoryContext, RetrievalContext retrievalContext) {
        List<String> segments = new ArrayList<>();
        if (memoryContext.summary() != null && !memoryContext.summary().isBlank()) {
            segments.add(memoryContext.summary());
        }
        retrievalContext.results().forEach(result -> segments.add(result.text()));

        Map<String, Object> userContext = new HashMap<>();
        userContext.put("tenantId", request.tenantId());
        userContext.put("userId", request.userId());

        return new RuntimeContext(memoryContext, retrievalContext, request.toolContext(), request.workflowContext(), userContext, request.systemContext(), segments);
    }
}