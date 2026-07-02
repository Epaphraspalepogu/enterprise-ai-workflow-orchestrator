package com.orchestrator.platform.knowledgememoryruntime.domain.model;

public record SearchResult(String resultId, String sourceId, String text, double score, Metadata metadata) {
}