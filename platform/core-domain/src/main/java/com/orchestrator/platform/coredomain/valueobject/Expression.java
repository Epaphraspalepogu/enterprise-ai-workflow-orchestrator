package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record Expression(String value) {
    public Expression {
        requireNonBlank(value, "expression");
    }
}