package com.orchestrator.platform.toolruntime.runtime;

import com.orchestrator.platform.toolruntime.pipeline.AuthorizationStage;
import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.security.AuthorizationContext;
import com.orchestrator.platform.toolruntime.security.AuthorizationService;

import java.util.Set;

public final class DefaultAuthorizationStage implements AuthorizationStage {

    private final AuthorizationService authorizationService;

    public DefaultAuthorizationStage(AuthorizationService authorizationService) {
        this.authorizationService = authorizationService;
    }

    @Override
    public void authorize(ToolRequest request) {
        authorizationService.authorize(new AuthorizationContext(
                request.context().tenantId(),
                request.context().userId(),
                request.definition().metadata().toolId(),
                Set.of("tool.execute")
        ));
    }
}