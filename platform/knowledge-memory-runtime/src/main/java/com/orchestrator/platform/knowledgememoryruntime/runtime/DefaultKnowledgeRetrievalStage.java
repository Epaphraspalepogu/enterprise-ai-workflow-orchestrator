package com.orchestrator.platform.knowledgememoryruntime.runtime;

import com.orchestrator.platform.knowledgememoryruntime.context.ContextRequest;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;
import com.orchestrator.platform.knowledgememoryruntime.providers.KnowledgeProvider;
import com.orchestrator.platform.knowledgememoryruntime.providers.RetrievalQuery;
import com.orchestrator.platform.knowledgememoryruntime.retrieval.KnowledgeRetrievalStage;

public final class DefaultKnowledgeRetrievalStage implements KnowledgeRetrievalStage {

    private final KnowledgeProvider knowledgeProvider;

    public DefaultKnowledgeRetrievalStage(KnowledgeProvider knowledgeProvider) {
        this.knowledgeProvider = knowledgeProvider;
    }

    @Override
    public RetrievalContext retrieve(ContextRequest request) {
        return knowledgeProvider.retrieve(new RetrievalQuery(request.query(), request.workflowContext()));
    }
}