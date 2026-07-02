package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record KnowledgeSourceReference(String sourceId) {
    public KnowledgeSourceReference {
        requireNonBlank(sourceId, "sourceId");
    }
}