package com.orchestrator.platform.knowledgememoryruntime.retrieval;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;

public interface DeduplicationStage {
    RetrievalContext deduplicate(RetrievalContext retrievalContext);
}