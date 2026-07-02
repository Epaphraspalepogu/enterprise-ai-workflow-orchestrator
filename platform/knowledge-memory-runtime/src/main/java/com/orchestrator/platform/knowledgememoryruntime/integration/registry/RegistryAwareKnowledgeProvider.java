package com.orchestrator.platform.knowledgememoryruntime.integration.registry;

import com.orchestrator.platform.knowledgememoryruntime.providers.KnowledgeProvider;
import com.orchestrator.platform.knowledgememoryruntime.providers.RetrievalQuery;
import com.orchestrator.platform.registry.integration.knowledge.KnowledgeRuntimeAssetResolver;

public final class RegistryAwareKnowledgeProvider implements KnowledgeProvider {

    private final KnowledgeProvider delegate;
    private final KnowledgeRuntimeAssetResolver resolver;

    public RegistryAwareKnowledgeProvider(KnowledgeProvider delegate, KnowledgeRuntimeAssetResolver resolver) {
        this.delegate = delegate;
        this.resolver = resolver;
    }

    @Override
    public com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext retrieve(RetrievalQuery query) {
        resolver.resolveCollections(query.query(), 25);
        return delegate.retrieve(query);
    }
}