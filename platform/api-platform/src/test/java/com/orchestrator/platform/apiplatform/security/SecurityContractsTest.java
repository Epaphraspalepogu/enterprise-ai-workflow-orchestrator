package com.orchestrator.platform.apiplatform.security;

import com.orchestrator.platform.apiplatform.security.authentication.AuthenticationMethod;
import com.orchestrator.platform.apiplatform.security.authentication.AuthenticationService;
import com.orchestrator.platform.apiplatform.security.authentication.Credentials;
import com.orchestrator.platform.apiplatform.security.authentication.Identity;
import com.orchestrator.platform.apiplatform.security.authorization.AuthorizationContext;
import com.orchestrator.platform.apiplatform.security.authorization.AuthorizationService;
import com.orchestrator.platform.apiplatform.security.authorization.Permission;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SecurityContractsTest {

    @Test
    void shouldAuthenticateAndAuthorizeUsingContracts() {
        AuthenticationService authenticationService = credentials ->
                new Identity(credentials.claims().getOrDefault("sub", "unknown"), Set.of("platform-admin"), "org-1", "ws-1", "prj-1");
        AuthorizationService authorizationService = (context, permission, resourceId) ->
                "workflow".equals(permission.resource()) && "read".equals(permission.action()) && context.workspaceId().equals("ws-1");

        Identity identity = authenticationService.authenticate(new Credentials(AuthenticationMethod.JWT, Map.of("sub", "alice")));
        boolean allowed = authorizationService.isAllowed(
                new AuthorizationContext(identity.userId(), identity.organizationId(), identity.workspaceId(), identity.projectId(), Map.of()),
                new Permission("workflow", "read"),
                "wf-1"
        );

        assertEquals("alice", identity.userId());
        assertTrue(allowed);
    }
}