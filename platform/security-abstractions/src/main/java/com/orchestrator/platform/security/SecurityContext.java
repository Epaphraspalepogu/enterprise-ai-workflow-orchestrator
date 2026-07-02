package com.orchestrator.platform.security;

import java.util.Optional;

public final class SecurityContext {

    private static final ThreadLocal<Principal> CURRENT = new ThreadLocal<>();

    private SecurityContext() {
    }

    public static void set(Principal principal) {
        CURRENT.set(principal);
    }

    public static Optional<Principal> get() {
        return Optional.ofNullable(CURRENT.get());
    }

    public static void clear() {
        CURRENT.remove();
    }
}