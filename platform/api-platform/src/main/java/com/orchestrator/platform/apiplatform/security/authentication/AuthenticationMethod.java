package com.orchestrator.platform.apiplatform.security.authentication;

public enum AuthenticationMethod {
    JWT,
    OAUTH2,
    OIDC,
    API_KEY,
    SESSION_TOKEN,
    SERVICE_ACCOUNT
}