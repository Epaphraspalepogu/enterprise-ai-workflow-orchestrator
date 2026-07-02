package com.orchestrator.platform.security;

import java.util.Optional;

public interface AuthenticationProvider {
    Optional<Principal> authenticate(String authorizationHeader);
}