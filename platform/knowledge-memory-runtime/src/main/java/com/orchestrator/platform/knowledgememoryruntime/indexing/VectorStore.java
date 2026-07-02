package com.orchestrator.platform.knowledgememoryruntime.indexing;

import java.util.List;

public interface VectorStore {
    List<VectorResult> search(VectorQuery query);
}