package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record ToolId(String value) {
    public ToolId {
        requireNonBlank(value, "toolId");
    }
}