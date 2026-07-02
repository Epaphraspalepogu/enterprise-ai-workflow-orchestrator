package com.orchestrator.platform.knowledgememoryruntime.ranking;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.SearchResult;

import java.util.List;

public interface RankingStrategy {
    List<SearchResult> rank(List<SearchResult> candidates);
}