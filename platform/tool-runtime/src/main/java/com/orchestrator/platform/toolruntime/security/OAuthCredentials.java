package com.orchestrator.platform.toolruntime.security;

public record OAuthCredentials(String clientId, String scope) implements Credentials {
    @Override
    public String type() {
        return "oauth";
    }
}