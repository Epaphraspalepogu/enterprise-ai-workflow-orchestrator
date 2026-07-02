package com.orchestrator.platform.knowledgememoryruntime.context;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;

public interface ContextBuilder {
    RuntimeContext build(ContextRequest request, MemoryContext memoryContext, RetrievalContext retrievalContext);
}