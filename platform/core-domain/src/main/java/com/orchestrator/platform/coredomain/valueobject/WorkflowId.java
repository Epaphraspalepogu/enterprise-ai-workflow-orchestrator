package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record WorkflowId(String value) {
    public WorkflowId {
        requireNonBlank(value, "workflowId");
    }
}