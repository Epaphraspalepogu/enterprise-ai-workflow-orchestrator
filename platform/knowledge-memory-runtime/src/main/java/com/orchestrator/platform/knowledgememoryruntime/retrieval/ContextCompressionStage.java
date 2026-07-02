package com.orchestrator.platform.knowledgememoryruntime.retrieval;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryContext;

public interface ContextCompressionStage {
    MemoryContext compress(MemoryContext memoryContext);
}