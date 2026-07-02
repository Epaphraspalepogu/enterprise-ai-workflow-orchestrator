package com.orchestrator.platform.apiplatform.security.authentication;

public interface AuthenticationService {
    Identity authenticate(Credentials credentials);
}