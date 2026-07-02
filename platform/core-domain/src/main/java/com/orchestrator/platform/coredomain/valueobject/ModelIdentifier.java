package com.orchestrator.platform.coredomain.valueobject;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public record ModelIdentifier(String provider, String model) {
    public ModelIdentifier {
        requireNonBlank(provider, "provider");
        requireNonBlank(model, "model");
    }
}