package com.orchestrator.platform.knowledgememoryruntime.domain.model;

public record Chunk(String chunkId, String text, Metadata metadata, int sequence) {
}