package com.orchestrator.platform.toolruntime.security;

public record ApiKeyCredentials(String keyId) implements Credentials {
    @Override
    public String type() {
        return "api-key";
    }
}