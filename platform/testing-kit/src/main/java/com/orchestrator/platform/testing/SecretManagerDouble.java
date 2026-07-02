package com.orchestrator.platform.testing;

import java.util.Map;

public final class SecretManagerDouble {

    private final Map<String, String> references;

    public SecretManagerDouble(Map<String, String> references) {
        this.references = Map.copyOf(references);
    }

    public String resolveReference(String key) {
        return references.get(key);
    }
}