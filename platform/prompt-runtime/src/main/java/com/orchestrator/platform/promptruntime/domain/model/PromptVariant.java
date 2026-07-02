package com.orchestrator.platform.promptruntime.domain.model;

public record PromptVariant(String variantId, String name, PromptTemplate template, String useCase) {
}