package com.orchestrator.platform.security;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertThrows;

class TenantScopeGuardTest {

    @Test
    void shouldRejectCrossTenantAccess() {
        AuthenticatedUser user = new AuthenticatedUser(
                "user_1",
                "ten_1",
                Set.of(Role.WORKFLOW_DEVELOPER),
                Set.of(),
                Set.of("workflow:write")
        );

        assertThrows(RuntimeException.class, () -> TenantScopeGuard.assertTenantAccess(user, "ten_2"));
    }
}