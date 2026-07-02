package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record PromptId(String value) {
    public PromptId {
        requireNonBlank(value, "promptId");
    }
}