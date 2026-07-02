package com.orchestrator.platform.coredomain.internal;

public final class DomainAssertions {

    private DomainAssertions() {
    }

    public static String requireNonBlank(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value;
    }
}