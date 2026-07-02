package com.orchestrator.platform.security;

import com.orchestrator.platform.common.model.ErrorCode;

import java.util.Map;
import java.util.Objects;

public final class TenantScopeGuard {

    private TenantScopeGuard() {
    }

    public static void assertTenantAccess(Principal principal, String resourceTenantId) {
        Objects.requireNonNull(principal, "principal must not be null");
        Objects.requireNonNull(resourceTenantId, "resourceTenantId must not be null");
        if (!resourceTenantId.equals(principal.tenantId())) {
            throw new com.orchestrator.platform.errors.SecurityException(
                    ErrorCode.AUTHORIZATION_ERROR,
                    "Cross-tenant access denied",
                    Map.of("principalTenantId", principal.tenantId(), "resourceTenantId", resourceTenantId)
            );
        }
    }
}