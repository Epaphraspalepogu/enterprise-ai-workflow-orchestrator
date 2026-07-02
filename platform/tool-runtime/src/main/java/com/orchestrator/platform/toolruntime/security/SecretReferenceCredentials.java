package com.orchestrator.platform.toolruntime.security;

import com.orchestrator.platform.coredomain.valueobject.SecretReference;

public record SecretReferenceCredentials(SecretReference secretReference) implements Credentials {
    @Override
    public String type() {
        return "secret-reference";
    }
}