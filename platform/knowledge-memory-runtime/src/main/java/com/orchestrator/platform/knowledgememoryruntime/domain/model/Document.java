package com.orchestrator.platform.knowledgememoryruntime.domain.model;

import java.util.List;

public record Document(String documentId, String title, String content, Metadata metadata, Tags tags, Categories categories, List<Chunk> chunks) {
    public Document {
        chunks = chunks == null ? List.of() : List.copyOf(chunks);
    }
}