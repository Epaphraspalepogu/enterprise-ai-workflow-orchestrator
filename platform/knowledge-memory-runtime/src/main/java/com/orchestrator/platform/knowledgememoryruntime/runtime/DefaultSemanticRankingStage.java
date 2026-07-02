package com.orchestrator.platform.knowledgememoryruntime.runtime;

import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;
import com.orchestrator.platform.knowledgememoryruntime.ranking.RankingStrategy;
import com.orchestrator.platform.knowledgememoryruntime.retrieval.SemanticRankingStage;

public final class DefaultSemanticRankingStage implements SemanticRankingStage {

    private final RankingStrategy rankingStrategy;

    public DefaultSemanticRankingStage(RankingStrategy rankingStrategy) {
        this.rankingStrategy = rankingStrategy;
    }

    @Override
    public RetrievalContext rank(RetrievalContext retrievalContext) {
        return new RetrievalContext(retrievalContext.query(), rankingStrategy.rank(retrievalContext.results()), retrievalContext.filters());
    }
}