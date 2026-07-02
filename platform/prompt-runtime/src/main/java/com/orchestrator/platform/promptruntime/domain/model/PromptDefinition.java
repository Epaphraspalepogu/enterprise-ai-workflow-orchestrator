package com.orchestrator.platform.promptruntime.domain.model;

import com.orchestrator.platform.coredomain.valueobject.PromptReference;

import java.util.List;

public record PromptDefinition(
        PromptReference reference,
        PromptMetadata metadata,
        PromptTemplate template,
        PromptVersion activeVersion,
        List<PromptVariant> variants
) {
    public PromptDefinition {
        variants = variants == null ? List.of() : List.copyOf(variants);
    }
}