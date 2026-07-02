package com.orchestrator.platform.knowledgememoryruntime.retrieval;

import com.orchestrator.platform.knowledgememoryruntime.context.ContextRequest;
import com.orchestrator.platform.knowledgememoryruntime.context.RuntimeContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;

public interface ContextAssemblyStage {
    RuntimeContext assemble(ContextRequest request, MemoryContext memoryContext, RetrievalContext retrievalContext);
}