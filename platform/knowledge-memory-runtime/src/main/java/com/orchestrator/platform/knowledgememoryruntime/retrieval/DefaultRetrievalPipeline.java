package com.orchestrator.platform.knowledgememoryruntime.retrieval;

import com.orchestrator.platform.knowledgememoryruntime.context.ContextRequest;
import com.orchestrator.platform.knowledgememoryruntime.context.RuntimeContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;

public final class DefaultRetrievalPipeline implements RetrievalPipeline {

    private final MemoryRetrievalStage memoryRetrievalStage;
    private final KnowledgeRetrievalStage knowledgeRetrievalStage;
    private final SemanticRankingStage semanticRankingStage;
    private final ContextCompressionStage contextCompressionStage;
    private final DeduplicationStage deduplicationStage;
    private final ContextAssemblyStage contextAssemblyStage;
    private final PolicyEvaluationStage policyEvaluationStage;

    public DefaultRetrievalPipeline(MemoryRetrievalStage memoryRetrievalStage,
                                    KnowledgeRetrievalStage knowledgeRetrievalStage,
                                    SemanticRankingStage semanticRankingStage,
                                    ContextCompressionStage contextCompressionStage,
                                    DeduplicationStage deduplicationStage,
                                    ContextAssemblyStage contextAssemblyStage,
                                    PolicyEvaluationStage policyEvaluationStage) {
        this.memoryRetrievalStage = memoryRetrievalStage;
        this.knowledgeRetrievalStage = knowledgeRetrievalStage;
        this.semanticRankingStage = semanticRankingStage;
        this.contextCompressionStage = contextCompressionStage;
        this.deduplicationStage = deduplicationStage;
        this.contextAssemblyStage = contextAssemblyStage;
        this.policyEvaluationStage = policyEvaluationStage;
    }

    @Override
    public RuntimeContext retrieve(ContextRequest request) {
        MemoryContext memoryContext = memoryRetrievalStage.retrieve(request);
        RetrievalContext retrievalContext = knowledgeRetrievalStage.retrieve(request);
        RetrievalContext ranked = semanticRankingStage.rank(retrievalContext);
        MemoryContext compressed = contextCompressionStage.compress(memoryContext);
        RetrievalContext deduplicated = deduplicationStage.deduplicate(ranked);
        RuntimeContext assembled = contextAssemblyStage.assemble(request, compressed, deduplicated);
        return policyEvaluationStage.evaluate(assembled);
    }
}