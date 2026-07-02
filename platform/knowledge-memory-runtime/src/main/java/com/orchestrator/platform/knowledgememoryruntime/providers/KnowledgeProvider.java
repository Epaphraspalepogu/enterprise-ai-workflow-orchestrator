package com.orchestrator.platform.knowledgememoryruntime.providers;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;

public interface KnowledgeProvider {
    RetrievalContext retrieve(RetrievalQuery query);
}