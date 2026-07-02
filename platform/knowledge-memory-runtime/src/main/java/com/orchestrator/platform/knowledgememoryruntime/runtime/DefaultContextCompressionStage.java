package com.orchestrator.platform.knowledgememoryruntime.runtime;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryContext;
import com.orchestrator.platform.knowledgememoryruntime.retrieval.ContextCompressionStage;

public final class DefaultContextCompressionStage implements ContextCompressionStage {
    @Override
    public MemoryContext compress(MemoryContext memoryContext) {
        return memoryContext;
    }
}