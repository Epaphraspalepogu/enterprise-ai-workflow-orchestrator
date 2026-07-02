package com.orchestrator.platform.workflowdefinition.query;

import com.orchestrator.platform.coredomain.valueobject.Version;

public record CompareWorkflowVersionsQuery(String workflowId, Version left, Version right) {
}