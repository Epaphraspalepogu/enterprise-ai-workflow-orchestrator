package com.orchestrator.platform.knowledgememoryruntime.runtime;

import com.orchestrator.platform.knowledgememoryruntime.context.ContextRequest;
import com.orchestrator.platform.knowledgememoryruntime.context.RuntimeContext;
import com.orchestrator.platform.knowledgememoryruntime.retrieval.RetrievalPipeline;

public final class DefaultKnowledgeMemoryRuntime implements KnowledgeMemoryRuntime {

    private final RetrievalPipeline retrievalPipeline;

    public DefaultKnowledgeMemoryRuntime(RetrievalPipeline retrievalPipeline) {
        this.retrievalPipeline = retrievalPipeline;
    }

    @Override
    public RuntimeContext buildContext(ContextRequest request) {
        return retrievalPipeline.retrieve(request);
    }
}