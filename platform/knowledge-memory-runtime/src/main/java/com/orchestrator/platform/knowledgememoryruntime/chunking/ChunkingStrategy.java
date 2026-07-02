package com.orchestrator.platform.knowledgememoryruntime.chunking;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.Chunk;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.Document;

import java.util.List;

public interface ChunkingStrategy {
    List<Chunk> chunk(Document document);
}