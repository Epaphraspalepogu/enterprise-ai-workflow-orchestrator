package com.orchestrator.platform.common.id;

import java.util.Objects;

public record TraceId(String value) {

    public TraceId {
        Objects.requireNonNull(value, "value must not be null");
        if (value.isBlank()) {
            throw new IllegalArgumentException("value must not be blank");
        }
    }
}