package com.orchestrator.platform.knowledgememoryruntime.retrieval;

import com.orchestrator.platform.knowledgememoryruntime.context.ContextRequest;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;

public interface KnowledgeRetrievalStage {
    RetrievalContext retrieve(ContextRequest request);
}