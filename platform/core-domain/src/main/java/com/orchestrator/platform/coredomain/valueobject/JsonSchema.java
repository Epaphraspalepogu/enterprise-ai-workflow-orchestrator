package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record JsonSchema(String value) {
    public JsonSchema {
        requireNonBlank(value, "jsonSchema");
        if (!(value.trim().startsWith("{") && value.trim().endsWith("}"))) {
            throw new IllegalArgumentException("jsonSchema must be a JSON object");
        }
    }
}