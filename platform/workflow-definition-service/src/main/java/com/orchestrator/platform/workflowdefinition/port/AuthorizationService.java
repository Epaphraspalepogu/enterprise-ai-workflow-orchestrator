package com.orchestrator.platform.workflowdefinition.port;

import com.orchestrator.platform.workflowdefinition.policy.WorkflowPermission;

public interface AuthorizationService {
    boolean hasPermission(String userId, String workspaceId, WorkflowPermission permission);
}