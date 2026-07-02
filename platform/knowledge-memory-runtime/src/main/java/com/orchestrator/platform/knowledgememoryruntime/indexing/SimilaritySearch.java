package com.orchestrator.platform.knowledgememoryruntime.indexing;

import java.util.List;

public interface SimilaritySearch {
    List<VectorResult> search(VectorQuery query);
}