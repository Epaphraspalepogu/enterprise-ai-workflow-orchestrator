package com.orchestrator.platform.coredomain.workflow;

import com.orchestrator.platform.coredomain.valueobject.JsonSchema;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record WorkflowVariable(String name, JsonSchema schema, String defaultValue) {
    public WorkflowVariable {
        requireNonBlank(name, "variableName");
        if (schema == null) {
            throw new IllegalArgumentException("schema must not be null");
        }
    }
}