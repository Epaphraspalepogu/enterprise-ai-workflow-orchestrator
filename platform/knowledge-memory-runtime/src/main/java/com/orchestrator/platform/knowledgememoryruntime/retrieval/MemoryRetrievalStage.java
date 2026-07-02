package com.orchestrator.platform.knowledgememoryruntime.retrieval;

import com.orchestrator.platform.knowledgememoryruntime.context.ContextRequest;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryContext;

public interface MemoryRetrievalStage {
    MemoryContext retrieve(ContextRequest request);
}