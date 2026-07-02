package com.orchestrator.platform.distributedexecution.worker;

import java.util.Map;

public record WorkerCapability(String name, int concurrencyLimit, Map<String, String> attributes) {
    public WorkerCapability {
        attributes = attributes == null ? Map.of() : Map.copyOf(attributes);
    }
}