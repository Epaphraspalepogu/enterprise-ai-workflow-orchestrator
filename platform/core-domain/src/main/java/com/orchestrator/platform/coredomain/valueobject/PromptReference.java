package com.orchestrator.platform.coredomain.valueobject;

public record PromptReference(PromptId promptId, Version version) {
    public PromptReference {
        if (promptId == null || version == null) {
            throw new IllegalArgumentException("promptId and version must not be null");
        }
    }
}