package com.orchestrator.platform.knowledgememoryruntime.indexing;

import java.util.List;

public interface HybridSearch {
    List<VectorResult> search(VectorQuery query, String keywordQuery);
}