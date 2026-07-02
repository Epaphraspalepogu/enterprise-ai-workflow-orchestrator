package com.orchestrator.platform.knowledgememoryruntime.runtime;

import com.orchestrator.platform.knowledgememoryruntime.context.ContextBuilder;
import com.orchestrator.platform.knowledgememoryruntime.context.ContextRequest;
import com.orchestrator.platform.knowledgememoryruntime.context.RuntimeContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;
import com.orchestrator.platform.knowledgememoryruntime.retrieval.ContextAssemblyStage;

public final class DefaultContextAssemblyStage implements ContextAssemblyStage {

    private final ContextBuilder contextBuilder;

    public DefaultContextAssemblyStage(ContextBuilder contextBuilder) {
        this.contextBuilder = contextBuilder;
    }

    @Override
    public RuntimeContext assemble(ContextRequest request, MemoryContext memoryContext, RetrievalContext retrievalContext) {
        return contextBuilder.build(request, memoryContext, retrievalContext);
    }
}