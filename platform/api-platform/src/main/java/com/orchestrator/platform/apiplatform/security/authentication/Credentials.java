package com.orchestrator.platform.apiplatform.security.authentication;

import java.util.Map;

public record Credentials(AuthenticationMethod method, Map<String, String> claims) {
    public Credentials {
        claims = claims == null ? Map.of() : Map.copyOf(claims);
    }
}