package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record NodeId(String value) {
    public NodeId {
        requireNonBlank(value, "nodeId");
    }
}