package com.orchestrator.platform.toolruntime.security;

public sealed interface Credentials permits ApiKeyCredentials, OAuthCredentials, SecretReferenceCredentials {
    String type();
}